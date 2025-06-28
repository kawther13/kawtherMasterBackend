package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.SaleTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SaleTransactionRepository extends JpaRepository<SaleTransaction, Long> {

    @Query("SELECT t FROM SaleTransaction t WHERE t.challenge.id = :challengeId")
    List<SaleTransaction> findByChallengeId(@Param("challengeId") Long challengeId);
}

