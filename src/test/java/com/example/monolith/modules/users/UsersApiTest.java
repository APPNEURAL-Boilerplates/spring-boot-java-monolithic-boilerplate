package com.example.monolith.modules.users;

import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class UsersApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listUsersReturnsSeedUser() throws Exception {
        mockMvc.perform(get("/api/v1/users"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.ok").value(true))
            .andExpect(jsonPath("$.data[0].id", notNullValue()))
            .andExpect(jsonPath("$.data[0].email").value("ada@example.com"));
    }

    @Test
    void createUserReturnsCreatedUser() throws Exception {
        mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Grace Hopper\",\"email\":\"grace@example.com\"}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", notNullValue()))
            .andExpect(jsonPath("$.ok").value(true))
            .andExpect(jsonPath("$.data.name").value("Grace Hopper"))
            .andExpect(jsonPath("$.data.email").value("grace@example.com"));
    }

    @Test
    void invalidCreateRequestReturnsValidationError() throws Exception {
        mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"\",\"email\":\"not-an-email\"}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.ok").value(false))
            .andExpect(jsonPath("$.error.code").value("VALIDATION_ERROR"));
    }

    @Test
    void invalidJsonReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.ok").value(false))
            .andExpect(jsonPath("$.error.code").value("INVALID_JSON"));
    }

    @Test
    void updateUserReturnsUpdatedUser() throws Exception {
        MvcResult created = mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Katherine Johnson\",\"email\":\"katherine@example.com\"}"))
            .andExpect(status().isCreated())
            .andReturn();

        String location = created.getResponse().getHeader("Location");

        mockMvc.perform(patch(location)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Katherine G. Johnson\"}"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data.name").value("Katherine G. Johnson"));
    }

    @Test
    void deleteUserReturnsNoContent() throws Exception {
        MvcResult created = mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Alan Turing\",\"email\":\"alan@example.com\"}"))
            .andExpect(status().isCreated())
            .andReturn();

        String location = created.getResponse().getHeader("Location");

        mockMvc.perform(delete(location))
            .andExpect(status().isNoContent());

        mockMvc.perform(get(location))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.error.code").value("NOT_FOUND"));
    }

    @Test
    void unknownRouteReturnsNotFound() throws Exception {
        mockMvc.perform(get("/api/v1/unknown"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.ok").value(false))
            .andExpect(jsonPath("$.error.code").value("NOT_FOUND"));
    }

    @Test
    void unsupportedMethodReturnsMethodNotAllowed() throws Exception {
        mockMvc.perform(put("/api/v1/users"))
            .andExpect(status().isMethodNotAllowed())
            .andExpect(jsonPath("$.ok").value(false))
            .andExpect(jsonPath("$.error.code").value("METHOD_NOT_ALLOWED"));
    }
}
