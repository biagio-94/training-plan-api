package it.hyperfit.trainingplan.api.dto;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class WorkoutDto {
    private UUID id;
    private UUID trainingPlanId;
    private String name;
    private Integer dayIndex;
    private String notes;
    private UUID phaseId;
    private List<WorkoutExerciseDto> exercises;
    private Double estimatedMinutes;
}
