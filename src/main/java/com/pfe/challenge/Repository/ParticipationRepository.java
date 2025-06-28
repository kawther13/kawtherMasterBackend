package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.Participation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParticipationRepository  extends JpaRepository<Participation, Long> {
    boolean existsByCodeAgenceAndChallenge(int codeAgence, Challenge challenge);

    List<Participation> findByChallengeIdAndEtat(Long challengeId, String etat);
}
