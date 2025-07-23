package com.pfe.challenge.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListeGagnantChefRegion {
    @Id
    @GeneratedValue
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

}
