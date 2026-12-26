package com.archflow.identity.controller;

import com.archflow.identity.repository.InMemoryUserRepository;
import com.archflow.identity.service.UserRegistrationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AuthControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        UserRegistrationService service =
                new UserRegistrationService(new InMemoryUserRepository());

        mockMvc = MockMvcBuilders.standaloneSetup(new AuthController(service))
                .build();
    }

    @Test
    void registersUserAndReturnsCreated() throws Exception {
        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email":"lesson4@example.com","fullName":"Lesson Four"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("lesson4@example.com"))
                .andExpect(jsonPath("$.fullName").value("Lesson Four"));
    }

    @Test
    void rejectsBlankEmail() throws Exception {
        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email":"   ","fullName":"Lesson Four"}
                                """))
                .andExpect(status().isBadRequest());
    }
}