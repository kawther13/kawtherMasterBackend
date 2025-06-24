package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ScoreRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScoreRuleRepository extends JpaRepository<ScoreRule, Long> {
    List<ScoreRule> findByChallengeId(Long challengeId);
}
