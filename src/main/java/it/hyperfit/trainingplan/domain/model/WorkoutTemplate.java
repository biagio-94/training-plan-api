package it.hyperfit.trainingplan.domain.model;

import it.hyperfit.trainingplan.domain.model.MesoCycle;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "workout_templates")
public class WorkoutTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "training_plan_id", nullable = false)
    private TrainingPlan trainingPlan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mesocycle_id")
    private MesoCycle mesoCycle;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer dayIndex;

    private String notes;

    @OneToMany(mappedBy = "workoutTemplate", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<WorkoutTemplateExercise> workoutTemplateExercises = new ArrayList<>();

    @Column(nullable = false, updatable = false)
    @Builder.Default
    private ZonedDateTime createdAt = ZonedDateTime.now();

    @Column(nullable = false)
    @Builder.Default
    private ZonedDateTime updatedAt = ZonedDateTime.now();
}