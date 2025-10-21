package it.hyperfit.trainingplan.api.dto;

import lombok.Data;

import java.util.List;

@Data
public class UpdateWorkoutRequest {
    private String name;
    private Integer dayIndex;
    private String notes;
    private List<WorkoutExerciseDto> exercises;
}
