package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Condition;
import com.pfe.challenge.Model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConditionRepository extends JpaRepository<Condition, Long> {

    List<Condition> findByChallengeId(Long challengeId);

}


