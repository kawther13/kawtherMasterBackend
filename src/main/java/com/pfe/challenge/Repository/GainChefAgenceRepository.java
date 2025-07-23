package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.GainChefAgence;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GainChefAgenceRepository extends JpaRepository<GainChefAgence, Long> {

    List<GainChefAgence> findByChallengeId(Long challengeId);
    @Modifying
    @Transactional
    @Query("DELETE FROM GainChefAgence g WHERE g.challengeId = :challengeId")
    void deleteByChallengeId(Long challengeId);
}
