package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.GainChefAgence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GainChefAgenceRepository extends JpaRepository<GainChefAgence, Long> {}
