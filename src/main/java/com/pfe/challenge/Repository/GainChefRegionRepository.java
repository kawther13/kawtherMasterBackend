package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.GainChefRegion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GainChefRegionRepository extends JpaRepository<GainChefRegion, Long> {}
