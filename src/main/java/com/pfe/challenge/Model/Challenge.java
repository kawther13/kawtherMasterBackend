package com.pfe.challenge.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Challenge {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;
        private LocalDate dateDebut;
        private LocalDate dateFin;
        private String description;

        // ✅ On garde ce qu'on veut exposer
        @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL, orphanRemoval = true)
        // coupe le retour du parent dans chaque ScoreRule
        private List<ScoreRule> scorerule = new ArrayList<>();

        @ManyToMany
        @JoinTable(
                name = "challenge_concerner",
                joinColumns = @JoinColumn(name = "challenge_id"),
                inverseJoinColumns = @JoinColumn(name = "concerner_id")
        )
        private List<Concerner> concerners = new ArrayList<>();

        @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL)
        @JsonIgnore
        private List<SaleTransaction> transactions = new ArrayList<>();


        @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL, orphanRemoval = true)
        @JsonIgnore
        private List<Condition> condition = new ArrayList<>();

        @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL, orphanRemoval = true)
        @JsonIgnore
        private List<ConditionGain> conditionGains = new ArrayList<>();

        @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL, orphanRemoval = true)
        @JsonBackReference
        private List<RolePalier> rolePaliers = new ArrayList<>();

        @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL, orphanRemoval = true)
        @JsonIgnore
        private List<ListeGainAgent> listeGainAgents = new ArrayList<>();

        @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL, orphanRemoval = true)
        @JsonIgnore
        private List<ListeGainCommercial> listeGainCommercials = new ArrayList<>();

        @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL, orphanRemoval = true)
        @JsonIgnore
        private List<ListeGainChefRegion> listeGainChefRegions = new ArrayList<>();

        @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL, orphanRemoval = true)
        @JsonIgnore
        private List<ListeGainChefAgence> listeGainChefAgences = new ArrayList<>();
    }
