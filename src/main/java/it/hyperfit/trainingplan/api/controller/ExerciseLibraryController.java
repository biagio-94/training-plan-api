package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.ConfiguredExerciseDto;
import it.hyperfit.trainingplan.api.dto.CreateConfiguredExerciseRequest;
import it.hyperfit.trainingplan.service.ExerciseLibraryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/me/library/exercises")
@RequiredArgsConstructor
public class ExerciseLibraryController {

    private final ExerciseLibraryService exerciseLibraryService;

    @GetMapping
    public ResponseEntity<List<ConfiguredExerciseDto>> getMyConfiguredExercises(@AuthenticationPrincipal UserDetails userDetails) {
        UUID currentUserId = UUID.fromString(userDetails.getUsername());
        List<ConfiguredExerciseDto> exercises = exerciseLibraryService.getMyConfiguredExercises(currentUserId);
        return ResponseEntity.ok(exercises);
    }

    @PostMapping
    public ResponseEntity<ConfiguredExerciseDto> addConfiguredExercise(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody CreateConfiguredExerciseRequest request) {
        UUID currentUserId = UUID.fromString(userDetails.getUsername());
        ConfiguredExerciseDto createdExercise = exerciseLibraryService.addConfiguredExercise(currentUserId, request);
        return new ResponseEntity<>(createdExercise, HttpStatus.CREATED);
    }

    @PutMapping("/{configuredExerciseId}")
    public ResponseEntity<ConfiguredExerciseDto> updateConfiguredExercise(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable UUID configuredExerciseId,
            @Valid @RequestBody CreateConfiguredExerciseRequest request) {
        UUID currentUserId = UUID.fromString(userDetails.getUsername());
        ConfiguredExerciseDto updatedExercise = exerciseLibraryService.updateConfiguredExercise(currentUserId, configuredExerciseId, request);
        return ResponseEntity.ok(updatedExercise);
    }

    @DeleteMapping("/{configuredExerciseId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteConfiguredExercise(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable UUID configuredExerciseId) {
        UUID currentUserId = UUID.fromString(userDetails.getUsername());
        exerciseLibraryService.deleteConfiguredExercise(currentUserId, configuredExerciseId);
    }
}