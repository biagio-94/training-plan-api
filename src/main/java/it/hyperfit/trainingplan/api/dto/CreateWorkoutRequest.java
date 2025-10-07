package it.hyperfit.trainingplan.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CreateWorkoutRequest {

    @NotBlank(message = "name cannot be blank")
    private String name;

    @NotNull(message = "dayIndex cannot be null")
    @Min(value = 0)
    private Integer dayIndex;

    private String notes;

    // The phaseId (macroCycleId) is optional at creation
    private UUID phaseId;
}