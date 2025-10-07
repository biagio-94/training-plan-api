package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.CreateMacroCycleRequest;
import it.hyperfit.trainingplan.api.dto.MacroCycleDto;
import it.hyperfit.trainingplan.api.dto.ReplaceMacroCyclesRequest;
import it.hyperfit.trainingplan.api.dto.UpdateMacroCycleRequest;
import it.hyperfit.trainingplan.service.MacroCycleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class MacroCycleController {

    private final MacroCycleService macroCycleService;

    @PutMapping("/training-plans/{trainingPlanId}/macrocycles")
    public ResponseEntity<List<MacroCycleDto>> replaceMacroCycles(
            @PathVariable UUID trainingPlanId,
            @Valid @RequestBody ReplaceMacroCyclesRequest request) {
        List<MacroCycleDto> updatedMacroCycles = macroCycleService.replaceMacroCycles(trainingPlanId, request.getMacrocycles());
        return ResponseEntity.ok(updatedMacroCycles);
    }

    @PostMapping("/training-plans/{trainingPlanId}/macrocycles")
    public ResponseEntity<MacroCycleDto> createMacroCycle(
            @PathVariable UUID trainingPlanId,
            @Valid @RequestBody CreateMacroCycleRequest request) {
        MacroCycleDto createdMacroCycle = macroCycleService.createMacroCycle(trainingPlanId, request);
        return new ResponseEntity<>(createdMacroCycle, HttpStatus.CREATED);
    }

    @PatchMapping("/macrocycles/{macroCycleId}")
    public ResponseEntity<MacroCycleDto> patchMacroCycle(
            @PathVariable UUID macroCycleId,
            @Valid @RequestBody UpdateMacroCycleRequest request) {
        MacroCycleDto updatedMacroCycle = macroCycleService.patchMacroCycle(macroCycleId, request);
        return ResponseEntity.ok(updatedMacroCycle);
    }

    @DeleteMapping("/macrocycles/{macroCycleId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMacroCycle(@PathVariable UUID macroCycleId) {
        macroCycleService.deleteMacroCycle(macroCycleId);
    }
}