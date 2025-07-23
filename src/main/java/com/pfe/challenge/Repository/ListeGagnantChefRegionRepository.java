package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ListeGagnantChefAgence;
import com.pfe.challenge.Model.ListeGagnantChefRegion;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ListeGagnantChefRegionRepository extends JpaRepository<ListeGagnantChefRegion, Long> {
    @Modifying
    @Transactional
    @Query("DELETE FROM ListeGagnantChefRegion g WHERE g.challengeId = :challengeId")
    void deleteAllByChallengeId(@Param("challengeId") Long challengeId);
    List<ListeGagnantChefRegion> findByChallengeId(Long challengeId);
}
