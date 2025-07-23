package com.pfe.challenge.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name = "classement")
public class Classement {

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

    private String role;


}

