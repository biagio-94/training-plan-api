package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.PaginatedExercisesDto;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ExerciseService {

    /**
     * Searches the public exercise library with optional filters and pagination.
     *
     * @param q Search query for name/description.
     * @param muscleGroups List of muscle groups to filter by.
     * @param equipment Equipment to filter by.
     * @param difficulty Difficulty level to filter by.
     * @param pageable Pageable object for pagination.
     * @return A paginated list of exercises.
     */
    PaginatedExercisesDto searchPublicExercises(
            String q,
            List<String> muscleGroups,
            String equipment,
            String difficulty,
            Pageable pageable
    );
}