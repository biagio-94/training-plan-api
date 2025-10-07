package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import it.hyperfit.trainingplan.domain.model.enums.ExerciseDifficulty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConfiguredExerciseDto {

    private UUID id;
    private String baseExerciseId;
    private String name;
    private Integer sets;
    private String reps;
    private String tempo;
    private BigDecimal rpe;
    private String notes;
    private Boolean hasProgression;
    private ProgressionDataDto progressionData;
    private Double estimatedMinutes;
    private List<String> primaryMuscles;
    private ExerciseDifficulty difficulty;
}