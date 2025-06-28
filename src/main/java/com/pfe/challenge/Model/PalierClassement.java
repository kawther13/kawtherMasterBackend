package com.pfe.challenge.Model;


import com.fasterxml.jackson.annotation.JsonBackReference;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class PalierClassement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int nbr;
    private double montant;

    @ManyToOne
    @JoinColumn(name = "role_palier_id")
    @JsonIgnore
    private RolePaliers rolePalier;

    public RolePaliers getRolePalier() {
        return rolePalier;
    }

    public void setRolePalier(RolePaliers rolePalier) {
        this.rolePalier = rolePalier;
    }
}