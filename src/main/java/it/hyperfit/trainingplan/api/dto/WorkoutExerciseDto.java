package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkoutExerciseDto {

    private UUID id;
    private String exerciseId;
    private String configuredExerciseId;
    private Integer position;
    private Integer sets;
    private String reps;
    private String tempo;
    private List<AppliedProgressionDto> progressions;
    private Double estimatedMinutes;
}