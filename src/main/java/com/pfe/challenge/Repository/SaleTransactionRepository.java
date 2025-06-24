package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ConditionProduitPack;
import com.pfe.challenge.Model.SaleTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SaleTransactionRepository extends JpaRepository<SaleTransaction, Long> {

    List<SaleTransaction> findByChallengeId(Long challengeId);
}
