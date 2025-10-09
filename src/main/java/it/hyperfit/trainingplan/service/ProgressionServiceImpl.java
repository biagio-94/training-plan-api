package it.hyperfit.trainingplan.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.CreatePrescriptionRequest;
import it.hyperfit.trainingplan.api.dto.PrescriptionDto;
import it.hyperfit.trainingplan.api.dto.ProgressionTypeDto;
import it.hyperfit.trainingplan.domain.model.ConfiguredExercise;
import it.hyperfit.trainingplan.domain.model.ProgressionRule;
import it.hyperfit.trainingplan.domain.model.ProgressionType;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.PrescriptionMapper;
import it.hyperfit.trainingplan.mapper.ProgressionRuleMapper;
import it.hyperfit.trainingplan.mapper.ProgressionTypeMapper;
import it.hyperfit.trainingplan.repository.ConfiguredExerciseRepository;
import it.hyperfit.trainingplan.repository.ProgressionRuleRepository;
import it.hyperfit.trainingplan.repository.ProgressionTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProgressionServiceImpl implements ProgressionService {

    private final ConfiguredExerciseRepository configuredExerciseRepository;
    private final ProgressionRuleRepository progressionRuleRepository;
    private final ProgressionTypeRepository progressionTypeRepository;
    private final PrescriptionMapper prescriptionMapper;
    private final ProgressionRuleMapper progressionRuleMapper;
    private final ProgressionTypeMapper progressionTypeMapper;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional
    public PrescriptionDto createPrescription(CreatePrescriptionRequest request) {
        ConfiguredExercise configuredExercise = prescriptionMapper.toEntity(request);
        ConfiguredExercise savedExercise = configuredExerciseRepository.save(configuredExercise);

        if (request.getRules() != null && !request.getRules().isEmpty()) {
            List<ProgressionRule> rules = request.getRules().stream()
                .map(progressionRuleMapper::toEntity)
                .peek(rule -> {
                    rule.setTargetId(savedExercise.getId().toString());
                    rule.setTargetTable(ConfiguredExercise.TABLE_NAME);
                })
                .collect(Collectors.toList());
            progressionRuleRepository.saveAll(rules);

            try {
                String progressionDataJson = objectMapper.writeValueAsString(request.getRules());
                savedExercise.setProgressionData(progressionDataJson);
                configuredExerciseRepository.save(savedExercise);
            } catch (JsonProcessingException e) {
                throw new RuntimeException("Error serializing progression rules", e);
            }
        }

        return prescriptionMapper.toDto(savedExercise);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProgressionTypeDto> getProgressionTypes() {
        List<ProgressionType> progressionTypes = progressionTypeRepository.findAll();
        return progressionTypes.stream()
                .map(progressionTypeMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deletePrescription(UUID prescriptionId) {
        ConfiguredExercise exercise = configuredExerciseRepository.findById(prescriptionId)
            .orElseThrow(() -> new ResourceNotFoundException("ConfiguredExercise", "id", prescriptionId));

        List<ProgressionRule> rules = progressionRuleRepository.findByTargetTableAndTargetId(
            ConfiguredExercise.TABLE_NAME,
            prescriptionId.toString()
        );
        progressionRuleRepository.deleteAll(rules);

        configuredExerciseRepository.delete(exercise);
    }
}