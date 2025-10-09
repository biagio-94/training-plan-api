package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;
import it.hyperfit.trainingplan.domain.model.enums.ExerciseDifficulty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExerciseDto {

    private UUID id;
    private String externalId;
    private String name;
    private String description;
    private List<String> primaryMuscles;
    private List<String> secondaryMuscles;
    private JsonNode muscleDistribution;
    private List<String> equipment;
    private ExerciseDifficulty difficulty;
    private List<String> tags;
    private BigDecimal averageRepTime;
    private BigDecimal estimatedMinutes;
    private JsonNode progressionData;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}