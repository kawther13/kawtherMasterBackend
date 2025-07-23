package com.pfe.challenge.Repository;


import com.pfe.challenge.Model.SaleTransactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SaleTransactionsRepository extends JpaRepository<SaleTransactions, Long> {

}
