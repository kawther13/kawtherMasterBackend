package com.pfe.challenge.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "condition_contrat")
public class Condition {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne

        @JoinColumn(name = "type_contrat_id")
        private TypeContrat typeContrat;
        private float prime;

        @ManyToMany
        @OnDelete(action = OnDeleteAction.CASCADE)
        @JoinTable(
                name = "condition_produit",
                joinColumns = @JoinColumn(name = "condition_id"),
                inverseJoinColumns = @JoinColumn(name = "produit_id")
        )
        private List<Produit> produits;

        @ManyToMany

        @JoinTable(
                name = "condition_pack",
                joinColumns = @JoinColumn(name = "condition_id"),
                inverseJoinColumns = @JoinColumn(name = "pack_id")
        )
        private List<Pack> packs;

        @ManyToOne
        @JoinColumn(name = "challenge_id")
        @JsonIgnore
        private Challenge challenge;
    }



