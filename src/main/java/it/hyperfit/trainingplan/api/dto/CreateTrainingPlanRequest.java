package it.hyperfit.trainingplan.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class CreateTrainingPlanRequest {

    @NotNull(message = "customerId cannot be null")
    private UUID customerId;

    @NotNull(message = "trainerId cannot be null")
    private UUID trainerId;

    @NotBlank(message = "name cannot be blank")
    private String name;

    private String description;

    private String notes;

    @NotNull(message = "totalMicrocycles cannot be null")
    @Min(value = 1, message = "totalMicrocycles must be at least 1")
    private Integer totalMicrocycles;

    @NotNull(message = "microcycleDurationDays cannot be null")
    @Min(value = 1, message = "microcycleDurationDays must be at least 1")
    private Integer microcycleDurationDays;

    @NotNull(message = "daysPerMicrocycle cannot be null")
    @Min(value = 1, message = "daysPerMicrocycle must be at least 1")
    private Integer daysPerMicrocycle;

    @NotNull(message = "startDate cannot be null")
    private LocalDate startDate;
}