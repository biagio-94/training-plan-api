package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import it.hyperfit.trainingplan.domain.model.enums.MacroCycleFocus;
import lombok.Data;

import java.time.ZonedDateTime;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MacroCycleDto {
    private UUID id;
    private UUID trainingPlanId;
    private String name;
    private MacroCycleFocus focus;
    private Integer startMicrocycle;
    private Integer endMicrocycle;
    private String notes;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}