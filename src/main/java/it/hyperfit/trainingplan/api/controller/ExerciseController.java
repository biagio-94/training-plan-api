package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.PaginatedExercisesDto;
import it.hyperfit.trainingplan.service.ExerciseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/exercises")
@RequiredArgsConstructor
public class ExerciseController {

    // private final ExerciseService exerciseService;

    // @GetMapping
    // public ResponseEntity<PaginatedExercisesDto> searchPublicExercises(
    //         @RequestParam(required = false) String q,
    //         @RequestParam(required = false) List<String> muscleGroups,
    //         @RequestParam(required = false) String equipment,
    //         @RequestParam(required = false) String difficulty,
    //         @RequestParam(defaultValue = "0") int page,
    //         @RequestParam(defaultValue = "20") int pageSize) {

    //     Pageable pageable = PageRequest.of(page, pageSize);
    //     PaginatedExercisesDto result = exerciseService.searchPublicExercises(q, muscleGroups, equipment, difficulty, pageable);
    //     return ResponseEntity.ok(result);
    // }
}