package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import it.hyperfit.trainingplan.domain.model.enums.TrainingPlanStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TrainingPlanDto {

    private UUID id;
    private UUID customerId;
    private UUID trainerId;
    private String name;
    private String description;
    private String notes;
    private Integer totalMicrocycles;
    private Integer microcycleDurationDays;
    private Integer daysPerMicrocycle;
    private LocalDate startDate;
    private LocalDate endDate;
    private TrainingPlanStatus status;
    private Integer version;
    private UUID createdBy;
    private UUID updatedBy;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
    private List<MacroCycleDto> macroCycles;
    private List<MicrocycleDto> microcycles;
    private List<WorkoutTemplateDto> workoutTemplates;
}