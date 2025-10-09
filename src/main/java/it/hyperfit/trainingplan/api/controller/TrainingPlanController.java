package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.CreateTrainingPlanRequest;
import it.hyperfit.trainingplan.api.dto.TrainingPlanDto;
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

    @PostMapping
    public ResponseEntity<TrainingPlanDto> createTrainingPlan(@Valid @RequestBody CreateTrainingPlanRequest request) {
        TrainingPlanDto createdPlan = trainingPlanService.createTrainingPlan(request);
        return new ResponseEntity<>(createdPlan, HttpStatus.CREATED);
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

    @PostMapping("/{trainingPlanId}/preview")
    public ResponseEntity<TrainingPlanDto> generatePlanPreview(@PathVariable UUID trainingPlanId) {
        TrainingPlanDto previewDto = trainingPlanService.generatePlanPreview(trainingPlanId);
        return ResponseEntity.ok(previewDto);
    }

    @PostMapping("/{trainingPlanId}/publish")
    public ResponseEntity<TrainingPlanDto> publishTrainingPlan(@PathVariable UUID trainingPlanId) {
        TrainingPlanDto publishedPlanDto = trainingPlanService.publishTrainingPlan(trainingPlanId);
        return ResponseEntity.ok(publishedPlanDto);
    }
}