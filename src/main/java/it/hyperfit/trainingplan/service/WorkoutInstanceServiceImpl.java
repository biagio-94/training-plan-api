package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import it.hyperfit.trainingplan.domain.model.*;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.repository.TrainingPlanRepository;
import it.hyperfit.trainingplan.repository.WorkoutInstanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WorkoutInstanceServiceImpl implements WorkoutInstanceService {

    // private final TrainingPlanRepository trainingPlanRepository;
    // private final WorkoutInstanceRepository workoutInstanceRepository;
    // private final ProgressionCalculationService progressionCalculationService;

    @Override
    public void generateWorkoutInstances(UUID trainingPlanId) {
        // Do nothing
    }
}
