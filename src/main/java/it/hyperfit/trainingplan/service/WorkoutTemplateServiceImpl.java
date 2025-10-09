package it.hyperfit.trainingplan.service;

import it.hyperfit.trainingplan.api.dto.AssignPrescriptionsToWorkoutTemplateRequest;
import it.hyperfit.trainingplan.api.dto.CreateWorkoutTemplateRequest;
import it.hyperfit.trainingplan.api.dto.WorkoutTemplateDto;
import it.hyperfit.trainingplan.domain.model.ConfiguredExercise;
import it.hyperfit.trainingplan.domain.model.MacroCycle;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import it.hyperfit.trainingplan.domain.model.WorkoutTemplate;
import it.hyperfit.trainingplan.domain.model.WorkoutTemplateExercise;
import it.hyperfit.trainingplan.exception.ResourceNotFoundException;
import it.hyperfit.trainingplan.mapper.WorkoutTemplateMapper;
import it.hyperfit.trainingplan.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkoutTemplateServiceImpl implements WorkoutTemplateService {

    private final WorkoutTemplateRepository workoutTemplateRepository;
    private final TrainingPlanRepository trainingPlanRepository;
    private final MacroCycleRepository macroCycleRepository;
    private final ConfiguredExerciseRepository configuredExerciseRepository;
    private final WorkoutTemplateExerciseRepository workoutTemplateExerciseRepository;
    private final WorkoutTemplateMapper workoutTemplateMapper;

    @Override
    @Transactional
    public WorkoutTemplateDto createWorkoutTemplate(CreateWorkoutTemplateRequest request) {
        TrainingPlan trainingPlan = trainingPlanRepository.findById(request.getTrainingPlanId())
            .orElseThrow(() -> new ResourceNotFoundException("TrainingPlan", "id", request.getTrainingPlanId()));

        MacroCycle macroCycle = null;
        if (request.getMacroCycleId() != null) {
            macroCycle = macroCycleRepository.findById(request.getMacroCycleId())
                .orElseThrow(() -> new ResourceNotFoundException("MacroCycle", "id", request.getMacroCycleId()));
        }

        WorkoutTemplate workoutTemplate = WorkoutTemplate.builder()
            .trainingPlan(trainingPlan)
            .macroCycle(macroCycle)
            .name(request.getName())
            .dayIndex(request.getDayIndex())
            .notes(request.getNotes())
            .build();

        WorkoutTemplate savedTemplate = workoutTemplateRepository.save(workoutTemplate);
        return workoutTemplateMapper.toDto(savedTemplate);
    }

    @Override
    @Transactional
    public WorkoutTemplateDto assignPrescriptionsToWorkoutTemplate(UUID workoutTemplateId, AssignPrescriptionsToWorkoutTemplateRequest request) {
        WorkoutTemplate workoutTemplate = workoutTemplateRepository.findById(workoutTemplateId)
            .orElseThrow(() -> new ResourceNotFoundException("WorkoutTemplate", "id", workoutTemplateId));

        workoutTemplateExerciseRepository.deleteAll(workoutTemplate.getWorkoutTemplateExercises());
        workoutTemplate.getWorkoutTemplateExercises().clear();

        List<ConfiguredExercise> prescriptions = configuredExerciseRepository.findAllById(request.getPrescriptionIds());
        if (prescriptions.size() != request.getPrescriptionIds().size()) {
            throw new ResourceNotFoundException("One or more prescriptions not found.");
        }

        AtomicInteger position = new AtomicInteger(0);
        List<WorkoutTemplateExercise> assignments = prescriptions.stream()
            .map(prescription -> WorkoutTemplateExercise.builder()
                .workoutTemplate(workoutTemplate)
                .exercise(prescription.getBaseExercise())
                .configuredExercise(prescription) // Link to the prescription
                .position(position.incrementAndGet())
                // The details (sets, reps, progressions) are now stored in the linked ConfiguredExercise
                // This makes ConfiguredExercise the single source of truth for the prescription
                .build())
            .collect(Collectors.toList());

        workoutTemplateExerciseRepository.saveAll(assignments);
        workoutTemplate.getWorkoutTemplateExercises().addAll(assignments);

        return workoutTemplateMapper.toDto(workoutTemplate);
    }

    @Override
    @Transactional
    public void deleteWorkoutTemplate(UUID workoutTemplateId) {
        if (!workoutTemplateRepository.existsById(workoutTemplateId)) {
            throw new ResourceNotFoundException("WorkoutTemplate", "id", workoutTemplateId);
        }
        workoutTemplateRepository.deleteById(workoutTemplateId);
    }
}