package it.hyperfit.trainingplan.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.ConfiguredExerciseDto;
import it.hyperfit.trainingplan.api.dto.CreateConfiguredExerciseRequest;
import it.hyperfit.trainingplan.api.dto.ProgressionDataDto;
import it.hyperfit.trainingplan.domain.model.ConfiguredExercise;
import it.hyperfit.trainingplan.domain.model.Exercise;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.TrainingPlanMapper;
import it.hyperfit.trainingplan.repository.ConfiguredExerciseRepository;
import it.hyperfit.trainingplan.repository.ExerciseRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ExerciseLibraryServiceImpl implements ExerciseLibraryService {

    private static final Logger log = LoggerFactory.getLogger(ExerciseLibraryServiceImpl.class);

    private final ConfiguredExerciseRepository configuredExerciseRepository;
    private final ExerciseRepository exerciseRepository;
    private final TrainingPlanMapper mapper;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ConfiguredExerciseDto> getMyConfiguredExercises(UUID userId) {
        List<ConfiguredExercise> exercises = configuredExerciseRepository.findByUserId(userId);
        List<ConfiguredExerciseDto> dtos = mapper.toConfiguredExerciseDtoList(exercises);
        // Manually map progressionData from JSON string to DTO
        for (int i = 0; i < exercises.size(); i++) {
            dtos.get(i).setProgressionData(fromJson(exercises.get(i).getProgressionData()));
        }
        return dtos;
    }

    @Override
    @Transactional
    public ConfiguredExerciseDto addConfiguredExercise(UUID userId, CreateConfiguredExerciseRequest request) {
        Exercise baseExercise = findExerciseOrThrow(request.getBaseExerciseId());

        ConfiguredExercise configuredExercise = mapper.toEntity(request);
        configuredExercise.setUserId(userId);
        configuredExercise.setBaseExercise(baseExercise);
        configuredExercise.setProgressionData(toJson(request.getProgressionData()));

        ConfiguredExercise savedExercise = configuredExerciseRepository.save(configuredExercise);
        return toDto(savedExercise);
    }

    @Override
    @Transactional
    public ConfiguredExerciseDto updateConfiguredExercise(UUID userId, UUID configuredExerciseId, CreateConfiguredExerciseRequest request) {
        ConfiguredExercise existingExercise = findConfiguredExerciseOrThrow(configuredExerciseId);
        validateUserOwnership(userId, existingExercise);

        // Update base exercise if it has changed
        if (!existingExercise.getBaseExercise().getId().equals(request.getBaseExerciseId())) {
            Exercise newBaseExercise = findExerciseOrThrow(request.getBaseExerciseId());
            existingExercise.setBaseExercise(newBaseExercise);
        }

        mapper.updateEntityFromRequest(request, existingExercise);
        existingExercise.setProgressionData(toJson(request.getProgressionData()));

        ConfiguredExercise updatedExercise = configuredExerciseRepository.save(existingExercise);
        return toDto(updatedExercise);
    }

    @Override
    @Transactional
    public void deleteConfiguredExercise(UUID userId, UUID configuredExerciseId) {
        ConfiguredExercise exerciseToDelete = findConfiguredExerciseOrThrow(configuredExerciseId);
        validateUserOwnership(userId, exerciseToDelete);
        configuredExerciseRepository.delete(exerciseToDelete);
    }

    private ConfiguredExerciseDto toDto(ConfiguredExercise entity) {
        ConfiguredExerciseDto dto = mapper.toDto(entity);
        dto.setProgressionData(fromJson(entity.getProgressionData()));
        return dto;
    }

    private Exercise findExerciseOrThrow(String id) {
        return exerciseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exercise", "id", id));
    }

    private ConfiguredExercise findConfiguredExerciseOrThrow(UUID id) {
        return configuredExerciseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ConfiguredExercise", "id", id));
    }

    private void validateUserOwnership(UUID userId, ConfiguredExercise exercise) {
        if (!exercise.getUserId().equals(userId)) {
            throw new AccessDeniedException("User does not have permission to modify this resource.");
        }
    }

    private String toJson(ProgressionDataDto dto) {
        if (dto == null) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(dto);
        } catch (JsonProcessingException e) {
            log.error("Could not serialize ProgressionData to JSON for exercise {}", dto, e);
            throw new IllegalStateException("Could not serialize ProgressionData to JSON", e);
        }
    }

    private ProgressionDataDto fromJson(String json) {
        if (json == null || json.isBlank()) {
            return null;
        }
        try {
            return objectMapper.readValue(json, ProgressionDataDto.class);
        } catch (IOException e) {
            log.error("Could not deserialize ProgressionData from JSON: {}", json, e);
            return null;
        }
    }
}