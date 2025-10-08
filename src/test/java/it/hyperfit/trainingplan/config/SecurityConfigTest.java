package it.hyperfit.trainingplan.config;

import com.nimbusds.jwt.JWTClaimsSet;
import it.hyperfit.trainingplan.api.controller.ExerciseController;
import it.hyperfit.trainingplan.service.ExerciseService;
import it.hyperfit.trainingplan.service.JwtService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ExerciseController.class)
@Import({SecurityConfig.class, JwtAuthenticationFilter.class})
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private ExerciseService exerciseService; // Mock the controller's dependency

    @Test
    @DisplayName("When request has no token, endpoint should return 401 Unauthorized")
    void whenNoToken_thenUnauthorized() throws Exception {
        mockMvc.perform(get("/exercises"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("When request has a valid token, endpoint should return 200 OK")
    void whenValidToken_thenOk() throws Exception {
        String validToken = "valid-token";
        JWTClaimsSet claims = new JWTClaimsSet.Builder()
                .subject(UUID.randomUUID().toString())
                .expirationTime(new Date(System.currentTimeMillis() + 1000 * 60 * 10))
                .build();

        when(jwtService.validateToken(validToken)).thenReturn(Optional.of(claims));

        mockMvc.perform(get("/exercises")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + validToken))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("When request has an invalid token, endpoint should return 401 Unauthorized")
    void whenInvalidToken_thenUnauthorized() throws Exception {
        String invalidToken = "invalid-token";
        when(jwtService.validateToken(invalidToken)).thenReturn(Optional.empty());

        mockMvc.perform(get("/exercises")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + invalidToken))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("When request has an expired token, endpoint should return 401 Unauthorized")
    void whenExpiredToken_thenUnauthorized() throws Exception {
        String expiredToken = "expired-token";
        when(jwtService.validateToken(expiredToken)).thenReturn(Optional.empty());

        mockMvc.perform(get("/exercises")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + expiredToken))
                .andExpect(status().isUnauthorized());
    }
}