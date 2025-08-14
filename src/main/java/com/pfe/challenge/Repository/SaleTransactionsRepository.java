package com.pfe.challenge.Repository;


import com.pfe.challenge.Model.SaleTransactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Repository
public interface SaleTransactionsRepository extends JpaRepository<SaleTransactions, Long> {
    @Query("SELECT s.produit AS produit, SUM(s.prime) AS total " +
            "FROM SaleTransactions s " +
            "WHERE s.codePar = :codePar " +
            "GROUP BY s.produit")
    List<Map<String, Object>> findProductsByParticipant(@Param("codePar") String codePar);

    @Query("SELECT COUNT(s.id) AS totalContrats, SUM(s.prime) AS revenuTotal " +
            "FROM SaleTransactions s " +
            "WHERE s.codePar = :codePar")
    Map<String, Object> findContratsEtRevenuByParticipant(@Param("codePar") String codePar);





    @Query("SELECT CONCAT(FUNCTION('YEAR', s.dateTransaction), '-', FUNCTION('WEEK', s.dateTransaction)) AS semaine, " +
            "s.produit AS produit, " +
            "SUM(s.prime) AS revenuTotal " +
            "FROM SaleTransactions s " +
            "WHERE s.codePar = :codePar " +
            "GROUP BY FUNCTION('YEAR', s.dateTransaction), FUNCTION('WEEK', s.dateTransaction), s.produit " +
            "ORDER BY FUNCTION('YEAR', s.dateTransaction), FUNCTION('WEEK', s.dateTransaction) ASC")
    List<Map<String, Object>> findRevenuParProduitParSemaine(@Param("codePar") String codePar);








}



