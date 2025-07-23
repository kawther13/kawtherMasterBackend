package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ListeGagnantChefRegion;
import com.pfe.challenge.Model.ListeGagnantSalarie;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ListeGagnantSalarieRepository extends JpaRepository<ListeGagnantSalarie, Long> {
    @Modifying
    @Transactional
    @Query("DELETE FROM ListeGagnantSalarie g WHERE g.challengeId = :challengeId")
    void deleteAllByChallengeId(@Param("challengeId") Long challengeId);
    List<ListeGagnantSalarie> findByChallengeId(Long challengeId);
}
