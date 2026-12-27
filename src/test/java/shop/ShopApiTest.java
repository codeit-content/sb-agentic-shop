package shop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ShopApiTest {
    @Autowired MockMvc api;

    @Test
    void userLookup() throws Exception {
        api.perform(get("/users/1")).andExpect(jsonPath("$.name").value("유진"));
        api.perform(get("/users/99")).andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("USER_NOT_FOUND"));
    }

    @Test
    void createAndUpdateProduct() throws Exception {
        api.perform(post("/products").contentType(APPLICATION_JSON)
                .content("""
                        {"name":"연필","price":500,"stock":10}
                        """)).andExpect(status().isCreated()).andExpect(jsonPath("$.id").isNumber());
        api.perform(put("/products/1").contentType(APPLICATION_JSON)
                .content("""
                        {"name":"머그컵","price":9000,"stock":8}
                        """)).andExpect(status().isOk());
        api.perform(get("/products/1")).andExpect(jsonPath("$.stock").value(8));
        api.perform(get("/users/1/cart")).andExpect(jsonPath("$[0].price").value(9000));
    }

    @Test
    void cartLifecycle() throws Exception {
        String path = "/users/2/cart/1";
        api.perform(post(path).contentType(APPLICATION_JSON).content("{\"quantity\":2}"))
                .andExpect(status().isCreated());
        api.perform(put(path).contentType(APPLICATION_JSON).content("{\"quantity\":4}"))
                .andExpect(jsonPath("$.quantity").value(4));
        api.perform(delete(path)).andExpect(status().isNoContent());
        api.perform(get("/users/2/cart")).andExpect(jsonPath("$").isEmpty());
        api.perform(get("/users/1/cart")).andExpect(jsonPath("$[0].quantity").value(3));
    }

    @Test
    void invalidQuantity() throws Exception {
        api.perform(put("/users/1/cart/1").contentType(APPLICATION_JSON).content("{\"quantity\":0}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.code").value("INVALID_REQUEST"));
    }

    @Test
    void ordersKeepOriginalPriceAndBelongToOneUser() throws Exception {
        api.perform(get("/users/2/orders")).andExpect(jsonPath("$[0].totalPrice").value(3000));
        api.perform(get("/users/2/orders/1")).andExpect(jsonPath("$.items[0].unitPrice").value(3000));
        api.perform(get("/users/1/orders/1")).andExpect(status().isNotFound());
    }
}
