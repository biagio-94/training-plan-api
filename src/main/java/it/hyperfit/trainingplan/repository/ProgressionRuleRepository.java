package it.hyperfit.trainingplan.repository;

import it.hyperfit.trainingplan.domain.model.ProgressionRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProgressionRuleRepository extends JpaRepository<ProgressionRule, UUID> {
    List<ProgressionRule> findByTargetTableAndTargetId(String targetTable, String targetId);
}