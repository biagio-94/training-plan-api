package it.hyperfit.trainingplan.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import it.hyperfit.trainingplan.domain.model.enums.MesocycleFocus;
import lombok.Data;

import java.time.ZonedDateTime;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MesoCycleDto {
    private UUID mesoCycleId;
    private UUID trainingPlanId;
    private String name;
    private MesocycleFocus focus;
    private Integer startMicrocycle;
    private Integer endMicrocycle;
    private String notes;
}