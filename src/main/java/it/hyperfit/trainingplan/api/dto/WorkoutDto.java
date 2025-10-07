package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkoutDto {

    private UUID id;
    private UUID trainingPlanId;
    private String name;
    private Integer dayIndex;
    private String notes;
    private UUID phaseId; // Corresponds to macroCycleId
    private List<WorkoutExerciseDto> exercises;
    private Double estimatedMinutes;
}