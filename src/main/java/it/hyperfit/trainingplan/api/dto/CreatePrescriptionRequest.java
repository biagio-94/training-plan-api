package it.hyperfit.trainingplan.api.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
public class CreatePrescriptionRequest {

    @NotNull
    private UUID trainingPlanId;

    private UUID macroCycleId; // Optional: can be linked to a phase

    @NotNull
    private UUID exerciseId;

    private Integer setsStart;

    private String repsStart;

    private BigDecimal rpeStart;

    private String tempo;

    private String notes;

    private List<ProgressionRuleDto> rules;

    public List<ProgressionRuleDto> getRules() {
        return rules;
    }
}