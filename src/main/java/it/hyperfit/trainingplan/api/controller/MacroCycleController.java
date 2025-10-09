package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.MacroCycleDto;
import it.hyperfit.trainingplan.api.dto.SetPhasesRequest;
import it.hyperfit.trainingplan.service.MacroCycleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/training-plans/{trainingPlanId}/phases")
@RequiredArgsConstructor
public class MacroCycleController {

    private final MacroCycleService macroCycleService;

    @PostMapping
    public ResponseEntity<List<MacroCycleDto>> setPhases(
            @PathVariable UUID trainingPlanId,
            @Valid @RequestBody SetPhasesRequest request) {
        List<MacroCycleDto> updatedPhases = macroCycleService.setPhases(trainingPlanId, request);
        return ResponseEntity.ok(updatedPhases);
    }
}