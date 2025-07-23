package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ListeGagnantAgent;
import com.pfe.challenge.Model.ListeGagnantChefAgence;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ListeGagnantChefAgenceRepository extends JpaRepository<ListeGagnantChefAgence, Long> {
    @Modifying
    @Transactional
    @Query("DELETE FROM ListeGagnantChefAgence g WHERE g.challengeId = :challengeId")
    void deleteAllByChallengeId(@Param("challengeId") Long challengeId);
    List<ListeGagnantChefAgence> findByChallengeId(Long challengeId);
}