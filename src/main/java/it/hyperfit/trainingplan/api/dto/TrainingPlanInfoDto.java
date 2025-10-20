package it.hyperfit.trainingplan.api.dto;

import it.hyperfit.trainingplan.domain.model.enums.TrainingPlanStatus;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class TrainingPlanInfoDto {

    private UUID trainingPlanId;
    private Integer totalMicrocycles;
    private Integer microcycleDurationDays;
    private Integer daysPerMicrocycle;
    private Integer numberOfWorkouts;
    private LocalDate startDate;
    private LocalDate endDate;
    private TrainingPlanStatus status;
}
