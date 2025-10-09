package it.hyperfit.trainingplan.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CreateWorkoutTemplateRequest {

    @NotNull
    private UUID trainingPlanId;

    private UUID macroCycleId;

    @NotBlank
    private String name;

    @NotNull
    private Integer dayIndex;

    private String notes;
}