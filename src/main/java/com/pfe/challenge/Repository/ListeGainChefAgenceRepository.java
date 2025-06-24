package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ListeGainChefAgence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ListeGainChefAgenceRepository extends JpaRepository<ListeGainChefAgence, Long> {

    List<ListeGainChefAgence> findByChallengeId(Long challengeId);
}
