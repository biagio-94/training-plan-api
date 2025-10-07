package it.hyperfit.trainingplan.api.dto;

import jakarta.validation.constraints.Min;
import lombok.Data;

import java.util.UUID;

@Data
public class UpdateWorkoutRequest {

    private String name;

    @Min(value = 0)
    private Integer dayIndex;

    private String notes;

    private UUID phaseId; // Can be used to move workout between phases
}