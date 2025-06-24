package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.PalierClassement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PalierClassementRepository extends JpaRepository<PalierClassement, Long> {

    List<PalierClassement> findByRolePalierId(Long rolePalierId);
}
