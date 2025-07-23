package com.pfe.challenge.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor

public class GainChefRegion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codePar;
    private int nombreContrats;
    private double totalPrime;
    private int score;
    private String email;
    private String nom;
    private String agence;
    private String region;
    private Long challengeId;
    private int rang;

    private double gain;

   /** @ManyToOne
    @JsonBackReference
    private Challenge challenge;*/

    public GainChefRegion(Long id, String codePar, int nombreContrats, double totalPrime, int score,
                          String email, String nom, String agence, String region, Long challengeId,
                          int rang, double gain) {
        this.id = id;
        this.codePar = codePar;
        this.nombreContrats = nombreContrats;
        this.totalPrime = totalPrime;
        this.score = score;
        this.email = email;
        this.nom = nom;
        this.agence = agence;
        this.region = region;
        this.challengeId = challengeId;
        this.rang = rang;
        this.gain = gain;
    }

}
