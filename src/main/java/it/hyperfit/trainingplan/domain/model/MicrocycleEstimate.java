package it.hyperfit.trainingplan.domain.model;

import io.hypersistence.utils.hibernate.type.json.JsonBinaryType;
import it.hyperfit.trainingplan.domain.model.TrainingPlan;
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
@Table(name = "microcycle_estimates")
public class MicrocycleEstimate {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "training_plan_id", nullable = false)
    private TrainingPlan trainingPlan;

    @Column(nullable = false)
    private Integer microcycleIndex;

    @Column(nullable = false)
    @Builder.Default
    private BigDecimal estimatedMinutes = BigDecimal.ZERO;

    @Type(JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private String details;

    @Column(nullable = false)
    @Builder.Default
    private ZonedDateTime updatedAt = ZonedDateTime.now();
}