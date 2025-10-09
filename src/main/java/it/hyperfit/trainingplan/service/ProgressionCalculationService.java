package it.hyperfit.trainingplan.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.ProgressionRuleDto;
import it.hyperfit.trainingplan.domain.model.ConfiguredExercise;
import it.hyperfit.trainingplan.domain.model.WorkoutTemplateExercise;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Service
public class ProgressionCalculationService {

    private final ObjectMapper objectMapper;

    public ProgressionCalculationService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CalculatedParams {
        private Integer sets;
        private String reps;
        private BigDecimal rpe;
    }

    public CalculatedParams calculate(WorkoutTemplateExercise exercise, int microcycleIndex) {
        if (exercise.getConfiguredExercise() == null || exercise.getConfiguredExercise().getProgressionData() == null) {
            return new CalculatedParams(exercise.getSets(), exercise.getReps(), null);
        }

        ConfiguredExercise prescription = exercise.getConfiguredExercise();
        CalculatedParams baseParams = new CalculatedParams(prescription.getSets(), prescription.getReps(), prescription.getRpe());

        try {
            List<ProgressionRuleDto> rules = objectMapper.readValue(prescription.getProgressionData(), new TypeReference<>() {});
            return applyRules(baseParams, rules, microcycleIndex);
        } catch (JsonProcessingException e) {
            return baseParams;
        }
    }

    private CalculatedParams applyRules(CalculatedParams baseParams, List<ProgressionRuleDto> rules, int targetMicrocycle) {
        BigDecimal totalRpeChange = BigDecimal.ZERO;
        int totalSetsChange = 0;
        int totalRepsChange = 0;

        for (ProgressionRuleDto rule : rules) {
            if (targetMicrocycle < rule.getStartMicrocycle()) {
                continue;
            }

            JsonNode params = rule.getParams();
            double change = params.has("change") ? params.get("change").asDouble(0) : 0;
            int freq = params.has("freq") ? params.get("freq").asInt(1) : 1;
            int duration = params.has("duration") ? params.get("duration").asInt(1) : 1;
            int repeat = params.has("repeat") ? params.get("repeat").asInt(1) : 1;
            int maxApps = params.has("maxApplications") ? params.get("maxApplications").asInt(Integer.MAX_VALUE) : Integer.MAX_VALUE;
            int startMC = rule.getStartMicrocycle();

            int applications = 0;
            for (int r = 0; r < repeat && applications < maxApps; r++) {
                int blockStartMC = startMC + (r * duration);
                for (int mc = blockStartMC; mc < blockStartMC + duration && applications < maxApps; mc += freq) {
                    if (mc > targetMicrocycle) {
                        break;
                    }
                    applications++;
                }
            }

            String type = rule.getProgressionTypeId();
            if (Objects.equals(type, "reps")) {
                totalRepsChange += (int) (applications * change);
            } else if (Objects.equals(type, "sets")) {
                totalSetsChange += (int) (applications * change);
            } else if (Objects.equals(type, "rpe")) {
                totalRpeChange = totalRpeChange.add(BigDecimal.valueOf(applications * change));
            }
        }

        int finalSets = baseParams.getSets() + totalSetsChange;
        BigDecimal finalRpe = baseParams.getRpe() != null ? baseParams.getRpe().add(totalRpeChange) : null;
        String finalReps = baseParams.getReps();
        try {
            int baseReps = Integer.parseInt(baseParams.getReps());
            finalReps = String.valueOf(baseReps + totalRepsChange);
        } catch (NumberFormatException e) {
            // Ignore if reps is not a simple number (e.g., a range)
        }

        return new CalculatedParams(finalSets, finalReps, finalRpe);
    }
}