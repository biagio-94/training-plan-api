package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.AssignPrescriptionsToWorkoutTemplateRequest;
import it.hyperfit.trainingplan.api.dto.CreateWorkoutTemplateRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutTemplateDto;

import java.util.UUID;

public interface WorkoutTemplateService {

    /**
     * Creates a new workout template.
     *
     * @param request The request DTO containing the template details.
     * @return The created WorkoutTemplateDto.
     */
    WorkoutTemplateDto createWorkoutTemplate(CreateWorkoutTemplateRequest request);

    /**
     * Assigns a list of exercise prescriptions to a workout template.
     *
     * @param workoutTemplateId The ID of the workout template.
     * @param request The request DTO containing the list of prescription IDs.
     * @return The updated WorkoutTemplateDto.
     */
    WorkoutTemplateDto assignPrescriptionsToWorkoutTemplate(UUID workoutTemplateId, AssignPrescriptionsToWorkoutTemplateRequest request);

    /**
     * Deletes a workout template.
     *
     * @param workoutTemplateId The ID of the workout template to delete.
     */
    void deleteWorkoutTemplate(UUID workoutTemplateId);
}