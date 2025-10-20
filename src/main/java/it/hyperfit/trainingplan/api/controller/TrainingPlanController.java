package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.StartTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.StartTrainingPlanResponse;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
import it.hyperfit.trainingplan.api.dto.TrainingPlanInfoDto;
import it.hyperfit.trainingplan.api.dto.UpdateTrainingPlanRequest;
import it.hyperfit.trainingplan.service.TrainingPlanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/training-plans")
@RequiredArgsConstructor
public class TrainingPlanController {

    private final TrainingPlanService trainingPlanService;

    @PostMapping("/start")
    public ResponseEntity<StartTrainingPlanResponse> startTrainingPlan(@Valid @RequestBody StartTrainingPlanRequest request) {
        StartTrainingPlanResponse response = trainingPlanService.startTrainingPlan(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{trainingPlanId}")
    public ResponseEntity<TrainingPlanDto> getTrainingPlan(@PathVariable UUID trainingPlanId) {
        TrainingPlanDto trainingPlanDto = trainingPlanService.getTrainingPlanById(trainingPlanId);
        return ResponseEntity.ok(trainingPlanDto);
    }

    @DeleteMapping("/{trainingPlanId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTrainingPlan(@PathVariable UUID trainingPlanId) {
        trainingPlanService.deleteTrainingPlan(trainingPlanId);
    }

    @PatchMapping("/{trainingPlanId}")
    public ResponseEntity<TrainingPlanDto> patchTrainingPlan(@PathVariable UUID trainingPlanId, @Valid @RequestBody UpdateTrainingPlanRequest request) {
        TrainingPlanDto updatedPlan = trainingPlanService.patchTrainingPlan(trainingPlanId, request);
        return ResponseEntity.ok(updatedPlan);
    }

    @GetMapping("/{trainingPlanId}/info")
    public ResponseEntity<TrainingPlanInfoDto> getTrainingPlanInfo(@PathVariable UUID trainingPlanId) {
        TrainingPlanInfoDto trainingPlanInfoDto = trainingPlanService.getTrainingPlanInfoById(trainingPlanId);
        return ResponseEntity.ok(trainingPlanInfoDto);
    }
}