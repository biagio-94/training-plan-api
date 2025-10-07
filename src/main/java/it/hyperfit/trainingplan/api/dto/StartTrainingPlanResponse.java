package it.hyperfit.trainingplan.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StartTrainingPlanResponse {
    private UUID trainingPlanId;
}