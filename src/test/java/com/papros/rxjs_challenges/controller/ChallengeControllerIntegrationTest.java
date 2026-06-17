package com.papros.rxjs_challenges.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ChallengeControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAll_shouldReturnOk() throws Exception {
        mockMvc.perform(get("/api/challenges"))
                .andExpect(status().isOk());
    }

    @Test
    void getById_shouldReturn404_whenNotExists() throws Exception {
        mockMvc.perform(get("/api/challenges/99999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void create_shouldReturn400_whenTitleMissing() throws Exception {
        String invalidJson = """
                {
                  "mode": "pick-operator",
                  "data": "{}"
                }
                """;

        mockMvc.perform(post("/api/challenges")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest());
    }
}
