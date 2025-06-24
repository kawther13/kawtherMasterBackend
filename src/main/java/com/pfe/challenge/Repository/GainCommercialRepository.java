package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.GainCommercial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GainCommercialRepository extends JpaRepository<GainCommercial, Long> {}