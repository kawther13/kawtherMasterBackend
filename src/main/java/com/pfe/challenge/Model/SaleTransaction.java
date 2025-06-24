package com.pfe.challenge.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data // génère getters/setters/toString
@NoArgsConstructor
@AllArgsConstructor
public class SaleTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nameSale;
    private String  nameAgence;

    private int nbrContrat;
    private String typeContrat;
    private double prime;

    @ElementCollection
    private List<String> produits; // ✅ Liste

    @ElementCollection
    private List<String> packs; // ✅ Liste

    private String nomRegion;
    private String typeAgence;

    @ManyToOne
    @JoinColumn(name = "challenge_id")
    @JsonIgnore
    private Challenge challenge;
}

