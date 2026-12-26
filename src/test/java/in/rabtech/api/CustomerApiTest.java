package in.rabtech.api;

import in.rabtech.api.entity.Customer;
import in.rabtech.api.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CustomerApiTest {
    @Autowired MockMvc mvc;
    @Autowired CustomerRepository customers;

    @Test
    void createAndListCustomer() throws Exception {
        customers.deleteAll();
        mvc.perform(post("/api/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Asha Kumar\",\"email\":\"asha@example.com\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("Asha Kumar"));

        mvc.perform(get("/api/customers"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].email").value("asha@example.com"));
    }

    @Test
    void rejectsInvalidEmail() throws Exception {
        mvc.perform(post("/api/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Asha Kumar\",\"email\":\"wrong-email\"}"))
            .andExpect(status().isBadRequest());
    }
}
