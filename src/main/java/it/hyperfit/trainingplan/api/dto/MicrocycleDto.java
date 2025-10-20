package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MicrocycleDto {
    private UUID id;
    private UUID trainingPlanId;
    private Integer microcycleIndex;
    private UUID mesoCycleId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String notes;
    private List<WorkoutInstanceDto> workoutInstances;
}