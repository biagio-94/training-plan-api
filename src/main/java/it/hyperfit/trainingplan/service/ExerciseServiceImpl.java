package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.ExerciseDto;
import it.hyperfit.trainingplan.api.dto.PaginatedExercisesDto;
import it.hyperfit.trainingplan.domain.model.Exercise;
import it.hyperfit.trainingplan.domain.model.enums.ExerciseDifficulty;
import it.hyperfit.trainingplan.mapper.ExerciseMapper;
import it.hyperfit.trainingplan.repository.ExerciseRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExerciseServiceImpl implements ExerciseService {

    private final ExerciseRepository exerciseRepository;
    private final ExerciseMapper exerciseMapper;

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

            if (StringUtils.hasText(difficulty)) {
                try {
                    ExerciseDifficulty diffEnum = ExerciseDifficulty.valueOf(difficulty.toLowerCase());
                    predicates.add(cb.equal(root.get("difficulty"), diffEnum));
                } catch (IllegalArgumentException e) {
                    // Ignore invalid difficulty values
                }
            }

            // Note: Filtering by array contents (muscleGroups, equipment) with standard JPA Specification
            // is complex and often requires database-specific functions. This is a known limitation.
            // A more robust solution would involve using a native query or a library like Hypersistence Utils.

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Page<Exercise> exercisePage = exerciseRepository.findAll(spec, pageable);

        List<ExerciseDto> exerciseDtos = exercisePage.getContent().stream()
                .map(exerciseMapper::toDto)
                .collect(Collectors.toList());

        return new PaginatedExercisesDto(
                exercisePage.getNumber(),
                exercisePage.getSize(),
                exercisePage.getTotalElements(),
                exerciseDtos
        );
    }
}