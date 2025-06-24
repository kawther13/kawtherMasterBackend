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
@AllArgsConstructor
public class ListeGainChefAgence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int nbrContrat;
    private String typeContrat;
    private double prime;

    private String packs; // ✅ Liste de packs


    private String produits;
    private String nomAgence; // ✅ remplacé
    private String nameSale;
    private String typeAgence;
    private String role;

    @ManyToOne
    @JoinColumn(name = "challenge_id") // ✅ clé étrangère explicite
    @JsonBackReference
    private Challenge challenge;
}
