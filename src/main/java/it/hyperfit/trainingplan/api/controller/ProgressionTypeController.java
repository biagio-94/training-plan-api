package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.ProgressionTypeDto;
import it.hyperfit.trainingplan.service.ProgressionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/progression-types")
@RequiredArgsConstructor
public class ProgressionTypeController {

    // private final ProgressionService progressionService;

    // @GetMapping
    // public ResponseEntity<List<ProgressionTypeDto>> getProgressionTypes() {
    //     List<ProgressionTypeDto> progressionTypes = progressionService.getProgressionTypes();
    //     return ResponseEntity.ok(progressionTypes);
    // }
}