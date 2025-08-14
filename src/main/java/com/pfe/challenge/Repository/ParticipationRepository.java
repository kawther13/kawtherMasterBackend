package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.Participation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParticipationRepository  extends JpaRepository<Participation, Long> {
    boolean existsByCodeParAndChallenge(String codePar, Challenge challenge);
    List<Participation> findByChallengeIdAndEtat(Long challengeId, String etat);
    List<Participation> findByChallengeId(Long challengeId);

    @Query("SELECT p FROM Participation p WHERE p.etat = :etat AND p.challenge = :challenge")
    List<Participation> findByEtatAndChallenge(@Param("etat") String etat,
                                               @Param("challenge") Challenge challenge);

    long countByChallenge_IdAndEtat(Long challengeId, String etat);
    List<Participation> findByChallenge_IdAndEtat(Long challengeId, String etat);


    Long countByCodeParAndEtat(String codePar, String etat);

    @Query("SELECT p.challenge FROM Participation p WHERE p.codePar = :codePar AND p.etat = :etat")
    List<Challenge> findChallengesByCodeParAndEtat(String codePar, String etat);


    @Query("SELECT p.challenge FROM Participation p WHERE p.codePar = :codePar")
    List<Challenge> findChallengesByCodePar(String codePar);

    @Query("SELECT p.challenge FROM Participation p " +
            "WHERE p.codePar = :codePar AND p.etat = :etat " +
            "ORDER BY p.challenge.dateDebut ASC")
    List<Challenge> findChallengesByParticipantAndEtat(@Param("codePar") String codePar,
                                                       @Param("etat") String etat);

}

