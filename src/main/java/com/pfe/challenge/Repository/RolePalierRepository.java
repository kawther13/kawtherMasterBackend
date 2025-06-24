package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.RolePalier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface RolePalierRepository extends JpaRepository<RolePalier, Long> {
    List<RolePalier> findByChallengeId(Long challengeId);
}
