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

    private final WorkoutRepository workoutRepository;
    private final it.hyperfit.trainingplan.repository.WorkoutExerciseRepository workoutExerciseRepository;
    private final WorkoutMapper workoutMapper;
    private final WorkoutExerciseMapper workoutExerciseMapper;

    @Override
    @Transactional
    public WorkoutDto updateWorkout(UUID workoutId, UpdateWorkoutRequest request) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new ResourceNotFoundException("Workout", "id", workoutId));

        workoutMapper.updateWorkoutFromRequest(request, workout);

        if (request.getExercises() != null) {
            List<WorkoutExercise> exercises = new ArrayList<>();
            for (WorkoutExerciseDto exerciseDto : request.getExercises()) {
                WorkoutExercise exercise;
                if (exerciseDto.getId() != null) {
                    exercise = workoutExerciseRepository.findById(exerciseDto.getId())
                            .orElseThrow(() -> new ResourceNotFoundException("WorkoutExercise", "id", exerciseDto.getId()));
                } else {
                    exercise = new WorkoutExercise();
                    exercise.setWorkout(workout);
                }
                workoutExerciseMapper.updateWorkoutExerciseFromDto(exerciseDto, exercise);
                exercises.add(exercise);
            }
            workout.getExercises().clear();
            workout.getExercises().addAll(exercises);
        }

        Workout updatedWorkout = workoutRepository.save(workout);

        return workoutMapper.toDto(updatedWorkout);
    }
}
