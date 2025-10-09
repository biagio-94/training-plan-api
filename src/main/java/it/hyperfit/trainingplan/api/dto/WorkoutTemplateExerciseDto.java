package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkoutTemplateExerciseDto {
    private UUID id;
    private UUID exerciseId;
    private String exerciseName;
    private Integer position;
    private Integer sets;
    private String reps;
    private String tempo;
    private String notes;
    private BigDecimal estimatedMinutes;
    private List<ProgressionRuleDto> progressions;
}