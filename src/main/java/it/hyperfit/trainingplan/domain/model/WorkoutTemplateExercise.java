package it.hyperfit.trainingplan.domain.model;

import io.hypersistence.utils.hibernate.type.json.JsonBinaryType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "workout_template_exercises")
public class WorkoutTemplateExercise {

    public void setWorkoutTemplate(WorkoutTemplate workoutTemplate) {
    }

    public void setExercise(Exercise exercise) {
    }

    public void setConfiguredExercise(ConfiguredExercise prescription) {
    }

    public void setPosition(int incrementAndGet) {
    }

    public ConfiguredExercise getConfiguredExercise() {
        return configuredExercise;
    }

    public Exercise getExercise() {
        return exercise;
    }

    public Integer getPosition() {
        return position;
    }

    public String getNotes() {
        return notes;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout_template_id", nullable = false)
    private WorkoutTemplate workoutTemplate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "configured_exercise_id")
    private ConfiguredExercise configuredExercise;

    @Column(nullable = false)
    private Integer position;

    private Integer sets;

    private String reps;

    private String tempo;

    @Type(JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private String progressions;

    private String notes;

    private BigDecimal estimatedMinutes;

    @Column(nullable = false, updatable = false)
    @Builder.Default
    private ZonedDateTime createdAt = ZonedDateTime.now();

    @Column(nullable = false)
    @Builder.Default
    private ZonedDateTime updatedAt = ZonedDateTime.now();
}