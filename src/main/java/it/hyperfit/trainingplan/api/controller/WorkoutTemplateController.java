package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.AssignPrescriptionsToWorkoutTemplateRequest;
import it.hyperfit.trainingplan.api.dto.CreateWorkoutTemplateRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutTemplateDto;
import it.hyperfit.trainingplan.service.WorkoutTemplateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/workout-templates")
@RequiredArgsConstructor
public class WorkoutTemplateController {

    // private final WorkoutTemplateService workoutTemplateService;

    // @PostMapping
    // public ResponseEntity<WorkoutTemplateDto> createWorkoutTemplate(@Valid @RequestBody CreateWorkoutTemplateRequest request) {
    //     WorkoutTemplateDto createdTemplate = workoutTemplateService.createWorkoutTemplate(request);
    //     return new ResponseEntity<>(createdTemplate, HttpStatus.CREATED);
    // }

    // @PostMapping("/{workoutTemplateId}/assign-prescriptions")
    // public ResponseEntity<WorkoutTemplateDto> assignPrescriptions(
    //         @PathVariable UUID workoutTemplateId,
    //         @Valid @RequestBody AssignPrescriptionsToWorkoutTemplateRequest request) {
    //     WorkoutTemplateDto updatedTemplate = workoutTemplateService.assignPrescriptionsToWorkoutTemplate(workoutTemplateId, request);
    //     return ResponseEntity.ok(updatedTemplate);
    // }

    // @DeleteMapping("/{workoutTemplateId}")
    // @ResponseStatus(HttpStatus.NO_CONTENT)
    // public void deleteWorkoutTemplate(@PathVariable UUID workoutTemplateId) {
    //     workoutTemplateService.deleteWorkoutTemplate(workoutTemplateId);
    // }
}