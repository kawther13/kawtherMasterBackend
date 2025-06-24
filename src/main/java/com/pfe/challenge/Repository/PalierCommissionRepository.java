package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.PalierCommission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PalierCommissionRepository extends JpaRepository<PalierCommission, Long> {
    List<PalierCommission> findByRolePalierId(Long rolePalierId);

}
