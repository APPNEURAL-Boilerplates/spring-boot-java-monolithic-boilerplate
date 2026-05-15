package com.example.monolith.app;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class RootControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void rootReturnsAppMetadata() throws Exception {
        mockMvc.perform(get("/").header("X-Request-Id", "test-request-id"))
            .andExpect(status().isOk())
            .andExpect(header().string("X-Request-Id", "test-request-id"))
            .andExpect(jsonPath("$.ok").value(true))
            .andExpect(jsonPath("$.data.name", containsString("spring-boot-java-monolithic-boilerplate")))
            .andExpect(jsonPath("$.requestId").value("test-request-id"));
    }
}
