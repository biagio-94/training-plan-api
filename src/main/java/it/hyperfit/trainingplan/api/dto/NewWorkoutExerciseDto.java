package it.hyperfit.trainingplan.api.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class NewWorkoutExerciseDto {

    @NotNull
    private String exerciseId;

    private String configuredExerciseId;

    @NotNull
    private Integer position;

    private Integer sets;

    private String reps;

    private String tempo;

    private List<AppliedProgressionDto> progressions;
}