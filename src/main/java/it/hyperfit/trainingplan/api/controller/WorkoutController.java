package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.UpdateWorkoutRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutDto;
import it.hyperfit.trainingplan.service.WorkoutService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/workouts")
@RequiredArgsConstructor
public class WorkoutController {

    // private final WorkoutService workoutService;

    // @PutMapping("/{workoutId}")
    // public ResponseEntity<WorkoutDto> updateWorkout(
    //         @PathVariable UUID workoutId,
    //         @Valid @RequestBody UpdateWorkoutRequest request) {
    //     WorkoutDto updatedWorkout = workoutService.updateWorkout(workoutId, request);
    //     return ResponseEntity.ok(updatedWorkout);
    // }
}
