package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ListeGainAgent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ListeGainAgentRepository extends JpaRepository<ListeGainAgent, Long> {

    List<ListeGainAgent> findByChallengeId(Long challengeId);
}
