package it.hyperfit.trainingplan;

import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.StartTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.StartTrainingPlanResponse;
import it.hyperfit.trainingplan.api.dto.UpdateTrainingPlanRequest;
import it.hyperfit.trainingplan.service.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDate;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
public class TrainingPlanControllerIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private JwtService jwtService;

    private String jwtToken;
    private final UUID testUserId = UUID.fromString("a1b2c3d4-e5f6-7890-1234-567890abcdef");

    @BeforeEach
    void setUp() {
        // Generate a valid JWT for the test user
        jwtToken = jwtService.generateToken(testUserId);
    }

    @Test
    void shouldCreateGetPatchAndDeleteTrainingPlan() throws Exception {
        // 1. Create a new Training Plan
        StartTrainingPlanRequest createRequest = new StartTrainingPlanRequest();
        createRequest.setName("Full Body Strength Program");
        createRequest.setCustomerId(UUID.randomUUID());
        createRequest.setTrainerId(testUserId);
        createRequest.setTotalMicrocycles(12);
        createRequest.setMicrocycleDurationDays(7);
        createRequest.setDaysPerMicrocycle(3);
        createRequest.setStartDate(LocalDate.now().plusDays(1));

        MvcResult createResult = mockMvc.perform(post("/training-plans/start")
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.trainingPlanId").exists())
                .andReturn();

        String responseBody = createResult.getResponse().getContentAsString();
        StartTrainingPlanResponse createResponse = objectMapper.readValue(responseBody, StartTrainingPlanResponse.class);
        UUID trainingPlanId = createResponse.getTrainingPlanId();

        // 2. Get the created Training Plan
        mockMvc.perform(get("/training-plans/{trainingPlanId}", trainingPlanId)
                .header("Authorization", "Bearer " + jwtToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(trainingPlanId.toString()))
                .andExpect(jsonPath("$.name").value("Full Body Strength Program"));

        // 3. Patch the Training Plan
        UpdateTrainingPlanRequest patchRequest = new UpdateTrainingPlanRequest();
        patchRequest.setName("Updated Strength Program");

        mockMvc.perform(patch("/training-plans/{trainingPlanId}", trainingPlanId)
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(patchRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Strength Program"));

        // 4. Delete the Training Plan
        mockMvc.perform(delete("/training-plans/{trainingPlanId}", trainingPlanId)
                .header("Authorization", "Bearer " + jwtToken))
                .andExpect(status().isNoContent());

        // 5. Verify the Training Plan is deleted
        mockMvc.perform(get("/training-plans/{trainingPlanId}", trainingPlanId)
                .header("Authorization", "Bearer " + jwtToken))
                .andExpect(status().isNotFound());
    }
}