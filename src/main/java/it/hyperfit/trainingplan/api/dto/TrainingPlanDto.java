package it.hyperfit.trainingplan.api.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
public class TrainingPlanDto {
    private UUID id;
    private UUID customerId;
    private UUID trainerId;
    private String name;
    private String description;
    private Integer totalMicrocycles;
    private Integer daysPerMicrocycle;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    // private List<MesoCycleDto> mesoCycles;
}