package it.hyperfit.trainingplan.api.dto;

import it.hyperfit.trainingplan.domain.model.enums.TrainingPlanStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateTrainingPlanRequest {

    private String name;
    private String description;
    private String notes;
    private Integer totalMicrocycles;
    private Integer microcycleDurationDays;
    private Integer daysPerMicrocycle;
    private LocalDate startDate;
    private LocalDate endDate;
    private TrainingPlanStatus status;
}
