package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.AddExercisesToWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.CreateWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.UpdateExercisesInWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.UpdateWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutDto;
import it.hyperfit.trainingplan.service.WorkoutService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService workoutService;

    @PostMapping("/training-plans/{trainingPlanId}/workouts")
    public ResponseEntity<WorkoutDto> createWorkout(
            @PathVariable UUID trainingPlanId,
            @Valid @RequestBody CreateWorkoutRequest request) {
        WorkoutDto createdWorkout = workoutService.createWorkout(trainingPlanId, request);
        return new ResponseEntity<>(createdWorkout, HttpStatus.CREATED);
    }

    @PatchMapping("/workouts/{workoutId}")
    public ResponseEntity<WorkoutDto> patchWorkout(
            @PathVariable UUID workoutId,
            @Valid @RequestBody UpdateWorkoutRequest request) {
        WorkoutDto updatedWorkout = workoutService.patchWorkout(workoutId, request);
        return ResponseEntity.ok(updatedWorkout);
    }

    @DeleteMapping("/workouts/{workoutId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWorkout(@PathVariable UUID workoutId) {
        workoutService.deleteWorkout(workoutId);
    }

    @PostMapping("/workouts/{workoutId}/exercises")
    public ResponseEntity<WorkoutDto> addExercisesToWorkout(
            @PathVariable UUID workoutId,
            @Valid @RequestBody AddExercisesToWorkoutRequest request) {
        WorkoutDto updatedWorkout = workoutService.addExercisesToWorkout(workoutId, request);
        return ResponseEntity.ok(updatedWorkout);
    }

    @PatchMapping("/workouts/{workoutId}/exercises")
    public ResponseEntity<WorkoutDto> updateExercisesInWorkout(
            @PathVariable UUID workoutId,
            @Valid @RequestBody UpdateExercisesInWorkoutRequest request) {
        WorkoutDto updatedWorkout = workoutService.updateExercisesInWorkout(workoutId, request);
        return ResponseEntity.ok(updatedWorkout);
    }

    @DeleteMapping("/workouts/{workoutId}/exercises/{workoutExerciseId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeExerciseFromWorkout(
            @PathVariable UUID workoutId,
            @PathVariable UUID workoutExerciseId) {
        workoutService.removeExerciseFromWorkout(workoutId, workoutExerciseId);
    }
}