package com.pfe.challenge.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RolePaliers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String role;
    private String typeGain;

    @ManyToOne
    @JoinColumn(name = "challenge_id")
    @JsonIgnore
    private Challenge challenge;

    @OneToMany(mappedBy = "rolePalier", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<PalierClassement> palierClassements = new ArrayList<>();

    @OneToMany(mappedBy = "rolePalier", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<PalierIntervalle> palierIntervalles = new ArrayList<>();

    @OneToMany(mappedBy = "rolePalier", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<PalierCommission> commissions = new ArrayList<>();
}
