package it.hyperfit.trainingplan.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.AssignWorkoutsRequest;
import it.hyperfit.trainingplan.api.dto.MesoCycleDto;
import it.hyperfit.trainingplan.service.impl.MesoCycleServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MesoCycleController.class)
@WithMockUser
public class MesoCycleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MesoCycleServiceImpl mesoCycleService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testAssignWorkoutsToMesoCycle() throws Exception {
        UUID mesoCycleId = UUID.randomUUID();
        AssignWorkoutsRequest request = new AssignWorkoutsRequest();
        request.setWorkoutIds(Collections.singletonList(UUID.randomUUID()));
        MesoCycleDto mesoCycleDto = new MesoCycleDto();

        when(mesoCycleService.assignWorkoutsToMesoCycle(eq(mesoCycleId), any(List.class))).thenReturn(mesoCycleDto);

        mockMvc.perform(post("/mesocycles/{mesoCycleId}/workouts", mesoCycleId)
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }
}