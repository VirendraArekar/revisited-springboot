package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void addProductPersistsInTheSessionCart() throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/api/scope/sessionScope/add")
                        .param("product", "Book")
                        .session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]", is("Book")));

        mockMvc.perform(get("/api/scope/sessionScope").session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]", is("Book")));
    }

}
