package it.hyperfit.trainingplan.api.dto;

import it.hyperfit.trainingplan.domain.model.enums.TrainingPlanStatus;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateTrainingPlanRequest {

    private String name;

    private String description;

    private String notes;

    @Min(value = 1, message = "totalMicrocycles must be at least 1")
    private Integer totalMicrocycles;

    @Min(value = 1, message = "microcycleDurationDays must be at least 1")
    private Integer microcycleDurationDays;

    @Min(value = 1, message = "daysPerMicrocycle must be at least 1")
    private Integer daysPerMicrocycle;

    private LocalDate startDate;

    private LocalDate endDate;

    private TrainingPlanStatus status;
}