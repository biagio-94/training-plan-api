package it.hyperfit.trainingplan.domain.model;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "configured_exercises")
public class ConfiguredExercise {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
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

    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb")
    private String progressionData; // Storing as raw JSON string
}