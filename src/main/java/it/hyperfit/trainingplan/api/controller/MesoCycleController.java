package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.AssignWorkoutsRequest;
import it.hyperfit.trainingplan.api.dto.CreateMesoCycleRequest;
import it.hyperfit.trainingplan.api.dto.MesoCycleDto;
import it.hyperfit.trainingplan.api.dto.UpdateMesoCycleRequest;
import it.hyperfit.trainingplan.service.MesoCycleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/mesocycles")
@RequiredArgsConstructor
public class MesoCycleController {

    // private final MesoCycleService mesoCycleService;

    // @PutMapping("/training-plans/{trainingPlanId}/mesocycles")
    // public ResponseEntity<List<MesoCycleDto>> replaceMesoCycles(
    //         @PathVariable UUID trainingPlanId,
    //         @Valid @RequestBody List<CreateMesoCycleRequest> request) {
    //     List<MesoCycleDto> updatedPhases = mesoCycleService.replaceMesoCycles(trainingPlanId, request);
    //     return ResponseEntity.ok(updatedPhases);
    // }

    // @PostMapping("/training-plans/{trainingPlanId}/mesocycles")
    // public ResponseEntity<MesoCycleDto> createMesoCycle(
    //         @PathVariable UUID trainingPlanId,
    //         @Valid @RequestBody CreateMesoCycleRequest request) {
    //     MesoCycleDto createdPhase = mesoCycleService.createMesoCycle(trainingPlanId, request);
    //     return new ResponseEntity<>(createdPhase, HttpStatus.CREATED);
    // }

    // @PatchMapping("/{mesoCycleId}")
    // public ResponseEntity<MesoCycleDto> patchMesaCycle(
    //         @PathVariable UUID mesoCycleId,
    //         @Valid @RequestBody UpdateMesoCycleRequest request) {
    //     MesoCycleDto updatedPhase = mesoCycleService.patchMesoCycle(mesoCycleId, request);
    //     return ResponseEntity.ok(updatedPhase);
    // }

    // @DeleteMapping("/{mesoCycleId}")
    // @ResponseStatus(HttpStatus.NO_CONTENT)
    // public void deleteMesoCycle(@PathVariable UUID mesoCycleId) {
    //     mesoCycleService.deleteMesoCycle(mesoCycleId);
    // }

    // @PostMapping("/{mesoCycleId}/workouts")
    // public ResponseEntity<MesoCycleDto> assignWorkoutsToMesoCycle(
    //         @PathVariable UUID mesoCycleId,
    //         @RequestBody AssignWorkoutsRequest request) {
    //     MesoCycleDto updatedMesoCycle = mesoCycleService.assignWorkoutsToMesoCycle(mesoCycleId, request.getWorkoutIds());
    //     return ResponseEntity.ok(updatedMesoCycle);
    // }
}