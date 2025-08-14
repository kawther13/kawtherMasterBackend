package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.Classement;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
    boolean existsByChallengeIdAndCodeParAndNombreContratsGreaterThan(Long challengeId, String codePar, int minContrats);


    @Query(value = """
        SELECT 
            COALESCE(SUM(total_prime), 0) AS revenuTotal,
            COALESCE(SUM(CASE WHEN LOWER(role) = 'agent' THEN nombre_contrats ELSE 0 END), 0) AS contratsAgents,
            COALESCE(SUM(CASE WHEN LOWER(role) = 'salarie' THEN nombre_contrats ELSE 0 END), 0) AS contratsSalaries
        FROM classement
        WHERE challenge_id = :challengeId
        """, nativeQuery = true)
    Object[] getRevenuEtContrats(@Param("challengeId") Long challengeId);

    Page<Classement> findByChallengeIdAndRole(Long challengeId, String role, Pageable pageable);
    List<Classement> findByChallengeIdAndCodePar(Long challengeId, String codePar);
}
