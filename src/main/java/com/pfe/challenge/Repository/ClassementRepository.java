package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.Classement;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClassementRepository  extends JpaRepository<Classement, Long> {

    @Transactional
    @Modifying
    @Query("DELETE FROM Classement c WHERE c.challengeId = :challengeId")
    void deleteByChallengeId(@Param("challengeId") Long challengeId);

    List<Classement> findByCodePar(String codePar);

    List<Classement> findByChallengeId(Long challengeId);

}
