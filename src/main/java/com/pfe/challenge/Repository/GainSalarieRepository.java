package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.GainSalarie;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GainSalarieRepository extends JpaRepository<GainSalarie, Long> {

    List<GainSalarie> findByChallengeId(Long challengeId);
    @Modifying
    @Transactional
    @Query("DELETE FROM GainSalarie g WHERE g.challengeId = :challengeId")
    void deleteByChallengeId(Long challengeId);
}
