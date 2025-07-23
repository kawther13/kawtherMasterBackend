package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.GainAgent;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GainAgentRepository extends JpaRepository<GainAgent, Long> {
    // Tu peux ajouter ici des méthodes personnalisées si nécessaire
    List<GainAgent> findByChallengeId(Long challengeId);
    @Modifying
    @Transactional
    @Query("DELETE FROM GainAgent g WHERE g.challengeId = :challengeId")
    void deleteByChallengeId(Long challengeId);
}
