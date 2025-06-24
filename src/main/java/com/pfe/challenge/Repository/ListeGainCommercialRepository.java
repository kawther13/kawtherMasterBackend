package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ListeGainCommercial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ListeGainCommercialRepository extends JpaRepository<ListeGainCommercial, Long> {

    List<ListeGainCommercial> findByChallengeId(Long challengeId);
}
