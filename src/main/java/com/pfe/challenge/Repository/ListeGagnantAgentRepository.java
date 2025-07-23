package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ListeGagnantAgent;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ListeGagnantAgentRepository extends JpaRepository<ListeGagnantAgent, Long> {
    @Modifying
    @Transactional
    @Query("DELETE FROM ListeGagnantAgent g WHERE g.challengeId = :challengeId")
    void deleteAllByChallengeId(@Param("challengeId") Long challengeId);


    List<ListeGagnantAgent> findByChallengeId(Long challengeId);
}


