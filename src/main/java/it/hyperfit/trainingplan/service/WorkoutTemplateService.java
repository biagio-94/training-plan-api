package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.AssignPrescriptionsToWorkoutTemplateRequest;
import it.hyperfit.trainingplan.api.dto.CreateWorkoutTemplateRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutTemplateDto;

import java.util.UUID;

public interface WorkoutTemplateService {

    /**
     * Creates a new workout template.
     *
     * @param request the request to create a new workout template
     * @return the created workout template
     */
    WorkoutTemplateDto createWorkoutTemplate(CreateWorkoutTemplateRequest request);

    /**
     * Assigns prescriptions to a workout template.
     *
     * @param workoutTemplateId the ID of the workout template
     * @param request           the request to assign prescriptions
     * @return the updated workout template
     */
    WorkoutTemplateDto assignPrescriptionsToWorkoutTemplate(UUID workoutTemplateId, AssignPrescriptionsToWorkoutTemplateRequest request);

    /**
     * Deletes a workout template.
     *
     * @param workoutTemplateId the ID of the workout template to delete
     */
    void deleteWorkoutTemplate(UUID workoutTemplateId);
}
