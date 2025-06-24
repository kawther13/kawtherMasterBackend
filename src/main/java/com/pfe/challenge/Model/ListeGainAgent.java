package com.pfe.challenge.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor

public class ListeGainAgent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int nbrContrat;
    private String typeContrat;
    private double prime;

    private String packs;


    private String produits;
    private String nomRegion;
    private String nameSale;
    private String typeAgence;
    private String role;

    @ManyToOne
    @JoinColumn(name = "challenge_id") // ✅ clé étrangère explicite
    @JsonBackReference
    private Challenge challenge;

    public String getPacks() {
        return packs;
    }

    public void setPacks(String packs) {
        this.packs = packs;
    }

    public ListeGainAgent(Long id, int nbrContrat, String typeContrat, double prime, String packs, String produits, String nomRegion, String nameSale, String typeAgence, String role, Challenge challenge) {
        this.id = id;
        this.nbrContrat = nbrContrat;
        this.typeContrat = typeContrat;
        this.prime = prime;
        this.packs = packs;
        this.produits = produits;
        this.nomRegion = nomRegion;
        this.nameSale = nameSale;
        this.typeAgence = typeAgence;
        this.role = role;
        this.challenge = challenge;
    }
}

