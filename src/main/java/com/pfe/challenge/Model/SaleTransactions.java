package com.pfe.challenge.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Entity
@Data // génère getters/setters/toString
@NoArgsConstructor
@AllArgsConstructor
public class SaleTransactions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codePar;
    private String produit;
    private double prime;
    private LocalDate dateTransaction;

    private String nomAgence;
    private String pack;
    private String typeContrat;
}
