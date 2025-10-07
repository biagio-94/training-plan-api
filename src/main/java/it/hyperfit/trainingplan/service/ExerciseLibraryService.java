package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.ConfiguredExerciseDto;
import it.hyperfit.trainingplan.api.dto.CreateConfiguredExerciseRequest;

import java.util.List;
import java.util.UUID;

public interface ExerciseLibraryService {

    /**
     * Retrieves all configured exercises for a specific user.
     *
     * @param userId The ID of the user.
     * @return A list of configured exercise DTOs.
     */
    List<ConfiguredExerciseDto> getMyConfiguredExercises(UUID userId);

    /**
     * Adds a new configured exercise to the user's library.
     *
     * @param userId The ID of the user.
     * @param request The request DTO for creating the exercise.
     * @return The created configured exercise DTO.
     */
    ConfiguredExerciseDto addConfiguredExercise(UUID userId, CreateConfiguredExerciseRequest request);

    /**
     * Updates an existing configured exercise in the user's library.
     *
     * @param userId The ID of the user.
     * @param configuredExerciseId The ID of the exercise to update.
     * @param request The request DTO with the updated data.
     * @return The updated configured exercise DTO.
     */
    ConfiguredExerciseDto updateConfiguredExercise(UUID userId, UUID configuredExerciseId, CreateConfiguredExerciseRequest request);

    /**
     * Deletes a configured exercise from the user's library.
     *
     * @param userId The ID of the user.
     * @param configuredExerciseId The ID of the exercise to delete.
     */
    void deleteConfiguredExercise(UUID userId, UUID configuredExerciseId);
}