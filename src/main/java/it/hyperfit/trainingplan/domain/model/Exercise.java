package it.hyperfit.trainingplan.domain.model;

import com.vladmihalcea.hibernate.type.array.ListArrayType;
import com.vladmihalcea.hibernate.type.json.JsonType;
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
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "exercises")
public class Exercise {

    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Type(ListArrayType.class)
    @Column(name = "primary_muscles", columnDefinition = "varchar[]")
    private List<String> primaryMuscles;

    @Type(ListArrayType.class)
    @Column(name = "secondary_muscles", columnDefinition = "varchar[]")
    private List<String> secondaryMuscles;

    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb")
    private String muscleDistribution;

    @Type(ListArrayType.class)
    @Column(columnDefinition = "varchar[]")
    private List<String> equipment;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "exercise_difficulty")
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private ExerciseDifficulty difficulty;

    @Type(ListArrayType.class)
    @Column(columnDefinition = "varchar[]")
    private List<String> tags;

    private BigDecimal averageRepTime;

    private BigDecimal estimatedMinutes;

    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb")
    private String progressionData;
}