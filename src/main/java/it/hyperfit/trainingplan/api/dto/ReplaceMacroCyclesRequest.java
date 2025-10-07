package it.hyperfit.trainingplan.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class ReplaceMacroCyclesRequest {

    @NotNull
    @Valid
    private List<CreateMacroCycleRequest> macrocycles;
}