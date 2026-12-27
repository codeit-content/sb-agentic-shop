package shop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Sql(scripts = {"/reset.sql", "/data.sql"})
@Sql(scripts = {"/reset.sql", "/data.sql"}, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
class OrderApiTest {
    @Autowired MockMvc api;

    @Test
    void onlyOwnerCanCancelOnce() throws Exception {
        api.perform(post("/users/1/orders/1/cancel")).andExpect(status().isNotFound());
        api.perform(post("/users/2/orders/1/cancel")).andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELLED"));
        api.perform(post("/users/2/orders/1/cancel")).andExpect(status().isConflict());
    }
}
