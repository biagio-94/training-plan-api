package it.hyperfit.trainingplan.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.ProgressionParams;
import it.hyperfit.trainingplan.api.dto.ProgressionRuleDto;
import it.hyperfit.trainingplan.domain.model.ConfiguredExercise;
import it.hyperfit.trainingplan.domain.model.WorkoutTemplateExercise;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ProgressionCalculationService {

    // private final ObjectMapper objectMapper;

    // public ProgressionParams calculate(WorkoutTemplateExercise exercise, int microcycleIndex) {
    //     ProgressionParams baseParams = new ProgressionParams();
    //     baseParams.setSets(exercise.getSets());
    //     baseParams.setReps(exercise.getReps());

    //     if (exercise.getConfiguredExercise() == null || exercise.getConfiguredExercise().getProgressionData() == null) {
    //         return baseParams;
    //     }

    //     ConfiguredExercise prescription = exercise.getConfiguredExercise();
    //     baseParams.setSets(prescription.getSets());
    //     baseParams.setReps(prescription.getReps());
    //     baseParams.setRpe(prescription.getRpe());

    //     try {
    //         List<ProgressionRuleDto> rules = objectMapper.readValue(prescription.getProgressionData(), new TypeReference<>() {});
    //         return applyRules(baseParams, rules, microcycleIndex);
    //     } catch (JsonProcessingException e) {
    //         return baseParams;
    //     }
    // }

    // private ProgressionParams applyRules(ProgressionParams baseParams, List<ProgressionRuleDto> rules, int targetMicrocycle) {
    //     BigDecimal totalRpeChange = BigDecimal.ZERO;
    //     int totalSetsChange = 0;
    //     int totalRepsChange = 0;

    //     for (ProgressionRuleDto rule : rules) {
    //         if (targetMicrocycle < rule.getStartMC()) {
    //             continue;
    //         }

    //         it.hyperfit.trainingplan.api.dto.ProgressionParams params = rule.getParams();
    //         double change = params.getChange() != null ? params.getChange() : 0;
    //         int freq = params.getFreq() != null ? params.getFreq() : 1;
    //         int duration = params.getDuration() != null ? params.getDuration() : 1;
    //         int repeat = params.getRepeat() != null ? params.getRepeat() : 1;
    //         int maxApps = params.getMaxApplications() != null ? params.getMaxApplications() : Integer.MAX_VALUE;
    //         int startMC = rule.getStartMC();

    //         int applications = 0;
    //         for (int r = 0; r < repeat && applications < maxApps; r++) {
    //             int blockStartMC = startMC + (r * duration);
    //             for (int mc = blockStartMC; mc < blockStartMC + duration && applications < maxApps; mc += freq) {
    //                 if (mc > targetMicrocycle) {
    //                     break;
    //                 }
    //                 applications++;
    //             }
    //         }

    //         String type = rule.getProgressionTypeId();
    //         if (Objects.equals(type, "reps")) {
    //             totalRepsChange += (int) (applications * change);
    //         } else if (Objects.equals(type, "sets")) {
    //             totalSetsChange += (int) (applications * change);
    //         } else if (Objects.equals(type, "rpe")) {
    //             totalRpeChange = totalRpeChange.add(BigDecimal.valueOf(applications * change));
    //         }
    //     }

    //     ProgressionParams finalParams = new ProgressionParams();
    //     finalParams.setSets(baseParams.getSets() + totalSetsChange);
    //     finalParams.setRpe(baseParams.getRpe() != null ? baseParams.getRpe().add(totalRpeChange) : null);
    //     try {
    //         int baseReps = Integer.parseInt(baseParams.getReps());
    //         finalParams.setReps(String.valueOf(baseReps + totalRepsChange));
    //     } catch (NumberFormatException e) {
    //         finalParams.setReps(baseParams.getReps());
    //     }

    //     return finalParams;
    // }
}
