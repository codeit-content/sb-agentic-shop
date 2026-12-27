package shop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Sql(scripts = {"/reset.sql", "/data.sql"})
@Sql(scripts = {"/reset.sql", "/data.sql"}, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
class OrderApiTest {
    @Autowired MockMvc api;

    @Test
    void orderUsesCurrentPriceAndClearsCart() throws Exception {
        api.perform(put("/products/1").contentType(APPLICATION_JSON)
                .content("""
                        {"name":"머그컵","price":11000,"stock":10}
                        """)).andExpect(status().isOk());
        api.perform(post("/users/1/orders")).andExpect(status().isCreated())
                .andExpect(jsonPath("$.totalPrice").value(33000));
        api.perform(get("/products/1")).andExpect(jsonPath("$.stock").value(7));
        api.perform(get("/users/1/cart")).andExpect(jsonPath("$").isEmpty());
        api.perform(post("/users/1/orders")).andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("EMPTY_CART"));
    }

    @Test
    void insufficientStockRollsBackEntireOrder() throws Exception {
        api.perform(post("/users/1/cart/2").contentType(APPLICATION_JSON)
                .content("{\"quantity\":3}")).andExpect(status().isCreated());
        api.perform(post("/users/1/orders")).andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("OUT_OF_STOCK"));
        api.perform(get("/products/1")).andExpect(jsonPath("$.stock").value(10));
        api.perform(get("/products/2")).andExpect(jsonPath("$.stock").value(2));
        api.perform(get("/users/1/cart")).andExpect(jsonPath("$.length()").value(2));
        api.perform(get("/users/1/orders")).andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void onlyOwnerCanCancelOnce() throws Exception {
        api.perform(post("/users/1/orders/1/cancel")).andExpect(status().isNotFound());
        api.perform(post("/users/2/orders/1/cancel")).andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELLED"));
        api.perform(post("/users/2/orders/1/cancel")).andExpect(status().isConflict());
    }
}
