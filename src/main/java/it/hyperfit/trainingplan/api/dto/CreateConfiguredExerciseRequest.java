package it.hyperfit.trainingplan.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateConfiguredExerciseRequest {

    @NotNull
    private String baseExerciseId;

    @NotBlank
    private String name;

    private Integer sets;

    private String reps;

    private String tempo;

    private BigDecimal rpe;

    private String notes;

    private ProgressionDataDto progressionData;
}