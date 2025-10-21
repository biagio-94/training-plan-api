package it.hyperfit.trainingplan.api.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class StartTrainingPlanResponse {
    private UUID trainingPlanId;
}