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


}
