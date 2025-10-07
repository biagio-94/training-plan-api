package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import it.hyperfit.trainingplan.domain.model.enums.ExerciseDifficulty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExerciseDto {

    private String id;
    private String name;
    private String description;
    private List<String> primaryMuscles;
    private List<String> secondaryMuscles;
    private List<MuscleDistributionDto> muscleDistribution;
    private List<String> equipment;
    private ExerciseDifficulty difficulty;
    private List<String> tags;
    private BigDecimal averageRepTime;
    private BigDecimal estimatedMinutes;
    private Object progressionData; // Can be a complex object
}