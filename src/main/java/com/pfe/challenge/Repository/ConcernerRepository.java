package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Concerner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConcernerRepository extends JpaRepository<Concerner, Long> {
    // Tu peux ajouter ici des méthodes personnalisées si besoin

    @Query("SELECT c FROM Challenge ch JOIN ch.concerners c WHERE ch.id = :challengeId")
    List<Concerner> findAllByChallengeId(@Param("challengeId") Long challengeId);
}
