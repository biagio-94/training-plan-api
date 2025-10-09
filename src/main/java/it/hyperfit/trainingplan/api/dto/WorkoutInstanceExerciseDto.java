package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkoutInstanceExerciseDto {
    private UUID id;
    private UUID exerciseId;
    private String exerciseName;
    private Integer position;
    private Integer sets;
    private String reps;
    private String tempo;
    private String notes;
    private BigDecimal estimatedMinutes;
}