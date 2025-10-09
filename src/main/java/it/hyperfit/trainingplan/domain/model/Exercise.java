package it.hyperfit.trainingplan.domain.model;

import io.hypersistence.utils.hibernate.type.array.ListArrayType;
import io.hypersistence.utils.hibernate.type.json.JsonBinaryType;
import it.hyperfit.trainingplan.domain.model.enums.ExerciseDifficulty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "exercises")
public class Exercise {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String externalId;

    @Column(nullable = false)
    private String name;

    private String description;

    @Type(ListArrayType.class)
    @Column(name = "primary_muscles", columnDefinition = "text[]")
    private List<String> primaryMuscles;

    @Type(ListArrayType.class)
    @Column(name = "secondary_muscles", columnDefinition = "text[]")
    private List<String> secondaryMuscles;

    @Type(JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private String muscleDistribution;

    @Type(ListArrayType.class)
    @Column(name = "equipment", columnDefinition = "text[]")
    private List<String> equipment;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(columnDefinition = "exercise_difficulty")
    private ExerciseDifficulty difficulty;

    @Type(ListArrayType.class)
    @Column(name = "tags", columnDefinition = "text[]")
    private List<String> tags;

    private BigDecimal averageRepTime;

    private BigDecimal estimatedMinutes;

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
