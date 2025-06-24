package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.Produit;
import com.pfe.challenge.Model.SaleTransaction;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ChallengeRepository  extends JpaRepository<Challenge, Long> {

    Optional<Challenge> findByName(String name);

}
