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
@Table(name = ConfiguredExercise.TABLE_NAME)
public class ConfiguredExercise {

    public static final String TABLE_NAME = "configured_exercises";

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "base_exercise_id", nullable = false)
    private Exercise baseExercise;

    @Column(nullable = false)
    private String name;

    private Integer sets;

    private String reps;

    private String tempo;

    @Column(precision = 4, scale = 2)
    private BigDecimal rpe;

    private String notes;

    @Type(JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private String progressionData;

    @Column(nullable = false, updatable = false)
    @Builder.Default
    private ZonedDateTime createdAt = ZonedDateTime.now();

    @Column(nullable = false)
    @Builder.Default
    private ZonedDateTime updatedAt = ZonedDateTime.now();
}