package com.pfe.challenge.Model;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data // génère getters/setters/toString
@NoArgsConstructor

public class StatistiqueParticipant {
    private String codePar;
    private int nombreContrats;
    private double totalPrime;
    private int score;
    private Long challengeId; // lien au challenge

    public StatistiqueParticipant(String codePar, int nombreContrats, double totalPrime, int score, Long challengeId) {
        this.codePar = codePar;
        this.nombreContrats = nombreContrats;
        this.totalPrime = totalPrime;
        this.score = score;
        this.challengeId = challengeId;
    }
}

