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
    private Integer totalMicrocycles;
    private Integer daysPerMicrocycle;
    private String notes;
    private LocalDate startDate;
    private LocalDate endDate;
    private TrainingPlanStatus status;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
    private List<MesoCycleDto> mesoCycles;
    private List<MicrocycleDto> microcycles;
    private List<WorkoutTemplateDto> workoutTemplates;
}