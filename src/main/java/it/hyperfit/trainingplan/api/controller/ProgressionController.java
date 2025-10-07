package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.ProgressionDto;
import it.hyperfit.trainingplan.service.ProgressionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/progressions")
@RequiredArgsConstructor
public class ProgressionController {

    private final ProgressionService progressionService;

    @GetMapping
    public ResponseEntity<List<ProgressionDto>> getProgressionTypes(
            @RequestParam(defaultValue = "it") String locale) {
        List<ProgressionDto> progressionTypes = progressionService.getProgressionTypes(locale);
        return ResponseEntity.ok(progressionTypes);
    }
}