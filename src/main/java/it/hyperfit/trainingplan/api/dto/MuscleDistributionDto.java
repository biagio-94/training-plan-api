package it.hyperfit.trainingplan.api.dto;

import lombok.Data;

@Data
public class MuscleDistributionDto {
    private String muscle;
    private Double percent;
}