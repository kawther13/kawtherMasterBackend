package com.pfe.challenge.Model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Participant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String codePar;
    private String matricule;
    private String role;
    private String agence;
  //  private String region;
    private String nom;
    private String email;
    private String motDePasse;

    private String etat;

    @ManyToOne
    @JoinColumn(name = "region_id")
    @JsonBackReference
    private Region region;


}