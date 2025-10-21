package it.hyperfit.trainingplan.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.UpdateWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutDto;
import it.hyperfit.trainingplan.service.WorkoutService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(WorkoutController.class)
@WithMockUser
public class WorkoutControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WorkoutService workoutService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testUpdateWorkout() throws Exception {
        UUID workoutId = UUID.randomUUID();
        UpdateWorkoutRequest request = new UpdateWorkoutRequest();
        request.setName("New Workout Name");

        WorkoutDto workoutDto = new WorkoutDto();
        workoutDto.setId(workoutId);
        workoutDto.setName(request.getName());

        when(workoutService.updateWorkout(eq(workoutId), any(UpdateWorkoutRequest.class))).thenReturn(workoutDto);

        mockMvc.perform(put("/workouts/{workoutId}", workoutId)
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }
}
