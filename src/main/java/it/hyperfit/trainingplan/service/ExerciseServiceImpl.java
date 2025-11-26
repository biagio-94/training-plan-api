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

    // private final ExerciseRepository exerciseRepository;
    // private final ExerciseMapper exerciseMapper;

    @Override
    public PaginatedExercisesDto searchPublicExercises(String q, List<String> muscleGroups, String equipment, String difficulty, Pageable pageable) {
        return null;
    }
}