package it.hyperfit.trainingplan.domain.model;

import io.hypersistence.utils.hibernate.type.json.JsonBinaryType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import java.time.ZonedDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "progression_rules")
public class ProgressionRule {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID ownerUserId;

    @Column(nullable = false)
    private String targetTable;

    @Column(nullable = false)
    private String targetId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "progression_type_id")
    private ProgressionType progressionType;

    @Type(JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private String params;

    @Column(nullable = false)
    @Builder.Default
    private Integer startMicrocycle = 1;

    private Integer durationMicrocycles;

    private Integer maxApplications;

    @Type(JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private String conditions;

    @Column(nullable = false, updatable = false)
    @Builder.Default
    private ZonedDateTime createdAt = ZonedDateTime.now();

    @Column(nullable = false)
    @Builder.Default
    private ZonedDateTime updatedAt = ZonedDateTime.now();
}