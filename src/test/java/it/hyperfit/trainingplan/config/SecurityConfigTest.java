package it.hyperfit.trainingplan.config;

import it.hyperfit.trainingplan.api.controller.ExerciseController;
import it.hyperfit.trainingplan.service.ExerciseService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ExerciseController.class)
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExerciseService exerciseService;

    @Test
    @DisplayName("When request has no token, endpoint should return 401 Unauthorized")
    void whenNoToken_thenUnauthorized() throws Exception {
        mockMvc.perform(get("/exercises"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("When request has a valid JWT, endpoint should return 200 OK")
    void whenValidToken_thenOk() throws Exception {
        mockMvc.perform(get("/exercises").with(jwt()))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("When request has a JWT with authorities, endpoint should return 200 OK")
    void whenTokenWithAuthorities_thenOk() throws Exception {
        mockMvc.perform(get("/exercises")
                        .with(jwt().jwt(builder -> builder.claim("roles", "TRAINER"))))
                .andExpect(status().isOk());
    }
}