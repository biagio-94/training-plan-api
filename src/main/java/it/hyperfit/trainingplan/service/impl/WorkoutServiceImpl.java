package it.hyperfit.trainingplan.service.impl;

import it.hyperfit.trainingplan.api.dto.UpdateWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutDto;
import it.hyperfit.trainingplan.api.dto.WorkoutExerciseDto;
import it.hyperfit.trainingplan.domain.model.Workout;
import it.hyperfit.trainingplan.domain.model.WorkoutExercise;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.WorkoutExerciseMapper;
import it.hyperfit.trainingplan.mapper.WorkoutMapper;
import it.hyperfit.trainingplan.repository.WorkoutRepository;
import it.hyperfit.trainingplan.service.WorkoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkoutServiceImpl implements WorkoutService {

    // private final WorkoutRepository workoutRepository;
    // private final it.hyperfit.trainingplan.repository.WorkoutExerciseRepository workoutExerciseRepository;
    // private final WorkoutMapper workoutMapper;
    // private final WorkoutExerciseMapper workoutExerciseMapper;

    @Override
    public WorkoutDto updateWorkout(UUID workoutId, UpdateWorkoutRequest request) {
        return null;
    }
}
