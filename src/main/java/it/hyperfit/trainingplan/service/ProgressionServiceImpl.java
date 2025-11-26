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

    // private final ConfiguredExerciseRepository configuredExerciseRepository;
    // private final ProgressionRuleRepository progressionRuleRepository;
    // private final ProgressionTypeRepository progressionTypeRepository;
    // private final PrescriptionMapper prescriptionMapper;
    // private final ProgressionRuleMapper progressionRuleMapper;
    // private final ProgressionTypeMapper progressionTypeMapper;
    // private final ObjectMapper objectMapper;

    @Override
    public PrescriptionDto createPrescription(CreatePrescriptionRequest request) {
        return null;
    }

    @Override
    public List<ProgressionTypeDto> getProgressionTypes() {
        return null;
    }

    @Override
    public void deletePrescription(UUID prescriptionId) {
        // Do nothing
    }
}