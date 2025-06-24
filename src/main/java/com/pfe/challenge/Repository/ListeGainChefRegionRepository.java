package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ListeGainChefRegion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ListeGainChefRegionRepository extends JpaRepository<ListeGainChefRegion, Long> {


    List<ListeGainChefRegion> findByChallengeId(Long challengeId);
}
