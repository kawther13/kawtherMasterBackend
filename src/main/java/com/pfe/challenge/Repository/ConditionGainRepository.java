package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ConditionGain;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConditionGainRepository extends JpaRepository<ConditionGain, Long> {
    List<ConditionGain> findByChallengeId(Long challengeId);
    Optional<ConditionGain> findByChallengeIdAndRole(Long challengeId, String role);
}