package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.domain.model.*;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.repository.TrainingPlanRepository;
import it.hyperfit.trainingplan.repository.WorkoutInstanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WorkoutInstanceServiceImpl implements WorkoutInstanceService {

    private final TrainingPlanRepository trainingPlanRepository;
    private final WorkoutInstanceRepository workoutInstanceRepository;
    private final ProgressionCalculationService progressionCalculationService;

    @Override
    @Transactional
    public void generateWorkoutInstances(UUID trainingPlanId) {
        TrainingPlan trainingPlan = trainingPlanRepository.findById(trainingPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", trainingPlanId));

        // Clear existing instances to prevent duplicates if this is re-run
        workoutInstanceRepository.deleteAll(
            workoutInstanceRepository.findAllByTrainingPlanId(trainingPlanId)
        );

        List<WorkoutInstance> allInstances = new ArrayList<>();

        for (Microcycle microcycle : trainingPlan.getMicrocycles()) {
            for (WorkoutTemplate template : trainingPlan.getWorkoutTemplates()) {
                // Logic to decide if this template applies to this microcycle can be added here.
                // For now, we assume all templates apply to all microcycles.

                WorkoutInstance instance = WorkoutInstance.builder()
                        .workoutTemplate(template)
                        .microcycle(microcycle)
                        .build();

                List<WorkoutInstanceExercise> instanceExercises = new ArrayList<>();
                for (WorkoutTemplateExercise templateExercise : template.getWorkoutTemplateExercises()) {
                    ProgressionCalculationService.CalculatedParams params =
                            progressionCalculationService.calculate(templateExercise, microcycle.getMicrocycleIndex());

                    WorkoutInstanceExercise instanceExercise = WorkoutInstanceExercise.builder()
                            .workoutInstance(instance)
                            .workoutTemplateExercise(templateExercise)
                            .exercise(templateExercise.getExercise())
                            .position(templateExercise.getPosition())
                            .sets(params.getSets())
                            .reps(params.getReps())
                            .notes(templateExercise.getNotes())
                            // RPE and other calculated fields can be added here
                            .build();
                    instanceExercises.add(instanceExercise);
                }
                instance.setWorkoutInstanceExercises(instanceExercises);
                allInstances.add(instance);
            }
        }

        workoutInstanceRepository.saveAll(allInstances);
    }
}