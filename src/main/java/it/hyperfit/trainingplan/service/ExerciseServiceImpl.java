package it.hyperfit.trainingplan.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.hyperfit.trainingplan.api.dto.ExerciseDto;
import it.hyperfit.trainingplan.api.dto.MuscleDistributionDto;
import it.hyperfit.trainingplan.api.dto.PaginatedExercisesDto;
import it.hyperfit.trainingplan.domain.model.Exercise;
import it.hyperfit.trainingplan.domain.model.enums.ExerciseDifficulty;
import it.hyperfit.trainingplan.mapper.TrainingPlanMapper;
import it.hyperfit.trainingplan.repository.ExerciseRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciseServiceImpl implements ExerciseService {

    private final ExerciseRepository exerciseRepository;
    private final TrainingPlanMapper mapper;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional(readOnly = true)
    public PaginatedExercisesDto searchPublicExercises(String q, List<String> muscleGroups, String equipment, String difficulty, Pageable pageable) {

        Specification<Exercise> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.hasText(q)) {
                String pattern = "%" + q.toLowerCase() + "%";
                predicates.add(cb.or(
                    cb.like(cb.lower(root.get("name")), pattern),
                    cb.like(cb.lower(root.get("description")), pattern)
                ));
            }

            // NOTE: Filtering by array contents with standard JPA Specification is complex
            // and often requires database-specific functions or native queries.
            // This section is a placeholder for where such logic would go.
            // For PostgreSQL, a native query with the '&&' (array overlap) operator would be a good solution.
            if (muscleGroups != null && !muscleGroups.isEmpty()) {
                // Placeholder for muscle group filtering logic
            }
            if (StringUtils.hasText(equipment)) {
                // Placeholder for equipment filtering logic
            }

            if (StringUtils.hasText(difficulty)) {
                try {
                    ExerciseDifficulty diffEnum = ExerciseDifficulty.valueOf(difficulty.toLowerCase());
                    predicates.add(cb.equal(root.get("difficulty"), diffEnum));
                } catch (IllegalArgumentException e) {
                    // Ignore invalid difficulty values, or throw a custom validation exception
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Page<Exercise> exercisePage = exerciseRepository.findAll(spec, pageable);
        List<ExerciseDto> exerciseDtos = mapper.toExerciseDtoList(exercisePage.getContent());

        // Manually deserialize JSON fields for each DTO
        for(int i = 0; i < exercisePage.getContent().size(); i++) {
            Exercise exercise = exercisePage.getContent().get(i);
            ExerciseDto dto = exerciseDtos.get(i);
            dto.setMuscleDistribution(deserializeMuscleDistribution(exercise.getMuscleDistribution()));
            dto.setProgressionData(deserializeGenericJson(exercise.getProgressionData()));
        }

        return new PaginatedExercisesDto(
                exercisePage.getNumber(),
                exercisePage.getSize(),
                exercisePage.getTotalElements(),
                exerciseDtos
        );
    }

    private List<MuscleDistributionDto> deserializeMuscleDistribution(String json) {
        if (json == null || json.isBlank()) {
            return null;
        }
        try {
            return objectMapper.readValue(json, new TypeReference<>() {});
        } catch (IOException e) {
            // In a real app, log this error
            return null;
        }
    }

    private Object deserializeGenericJson(String json) {
        if (json == null || json.isBlank()) {
            return null;
        }
        try {
            return objectMapper.readValue(json, Object.class);
        } catch (IOException e) {
            return null;
        }
    }
}