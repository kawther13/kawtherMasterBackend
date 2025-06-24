package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ConditionProduitPack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConditionProduitPackRepository extends JpaRepository<ConditionProduitPack, Long> {}
