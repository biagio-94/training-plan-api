package it.hyperfit.trainingplan.mapper;

import it.hyperfit.trainingplan.api.dto.*;
import it.hyperfit.trainingplan.domain.model.*;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TrainingPlanMapper {

    // --- Entity to DTO ---

    @Mapping(source = "id", target = "trainingPlanId")
    StartTrainingPlanResponse toStartResponse(TrainingPlan trainingPlan);

    TrainingPlanDto toDto(TrainingPlan trainingPlan);

    @Mapping(source = "id", target = "macroCycleId")
    @Mapping(source = "trainingPlan.id", target = "trainingPlanId")
    MacroCycleDto toDto(MacroCycle macroCycle);

    List<MacroCycleDto> toMacroCycleDtoList(List<MacroCycle> macroCycles);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "trainingPlan.id", target = "trainingPlanId")
    @Mapping(source = "macroCycle.id", target = "phaseId")
    WorkoutDto toDto(Workout workout);

    List<WorkoutDto> toWorkoutDtoList(List<Workout> workouts);

    @Mapping(source = "exercise.id", target = "exerciseId")
    @Mapping(source = "configuredExercise.id", target = "configuredExerciseId")
    @Mapping(target = "progressions", ignore = true) // Handled in service
    WorkoutExerciseDto toDto(WorkoutExercise workoutExercise);

    // --- Request DTO to Entity ---

    TrainingPlan toEntity(StartTrainingPlanRequest request);

    void updateEntityFromRequest(UpdateTrainingPlanRequest request, @MappingTarget TrainingPlan entity);

    // --- MacroCycle Mappings ---

    MacroCycle toEntity(CreateMacroCycleRequest request);

    void updateEntityFromRequest(UpdateMacroCycleRequest request, @MappingTarget MacroCycle entity);

    // --- Workout Mappings ---

    Workout toEntity(CreateWorkoutRequest request);

    void updateEntityFromRequest(UpdateWorkoutRequest request, @MappingTarget Workout entity);

    @Mapping(target = "progressions", ignore = true) // Handled in service
    WorkoutExercise toEntity(NewWorkoutExerciseDto dto);

    @Mapping(target = "progressions", ignore = true) // Handled in service
    void updateEntityFromDto(WorkoutExerciseDto dto, @MappingTarget WorkoutExercise entity);

    // --- ConfiguredExercise Mappings ---

    @Mapping(source = "baseExerciseId", target = "baseExercise.id")
    @Mapping(target = "progressionData", ignore = true) // Handled in service
    ConfiguredExercise toEntity(CreateConfiguredExerciseRequest request);

    @Mapping(source = "baseExercise.id", target = "baseExerciseId")
    @Mapping(target = "progressionData", ignore = true) // Handled in service
    @Mapping(target = "primaryMuscles", source = "baseExercise.primaryMuscles")
    @Mapping(target = "difficulty", source = "baseExercise.difficulty")
    @Mapping(target = "hasProgression", expression = "java(entity.getProgressionData() != null && !entity.getProgressionData().isBlank())")
    ConfiguredExerciseDto toDto(ConfiguredExercise entity);

    List<ConfiguredExerciseDto> toConfiguredExerciseDtoList(List<ConfiguredExercise> entities);

    @Mapping(source = "baseExerciseId", target = "baseExercise.id")
    @Mapping(target = "progressionData", ignore = true) // Handled in service
    void updateEntityFromRequest(CreateConfiguredExerciseRequest request, @MappingTarget ConfiguredExercise entity);

    // --- Exercise Mappings ---

    @Mapping(target = "muscleDistribution", ignore = true) // Handled in service
    @Mapping(target = "progressionData", ignore = true) // Handled in service
    ExerciseDto toDto(Exercise exercise);

    List<ExerciseDto> toExerciseDtoList(List<Exercise> exercises);

    // --- ProgressionType Mappings ---

    @Mapping(target = "defaultParams", ignore = true) // Handled in service
    ProgressionDto toDto(ProgressionType progressionType);

    List<ProgressionDto> toProgressionDtoList(List<ProgressionType> progressionTypes);

    // --- UserSettings Mappings ---

    UserSettingsDto toDto(UserSettings userSettings);

    void updateEntityFromDto(UserSettingsDto dto, @MappingTarget UserSettings entity);
}