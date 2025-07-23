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
public class Participation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codePar;     // identifiant du participant (lié à Participant.codePar)
    private String nom;         // nom du participant
    private String email;       // email du participant
    private String role;        // rôle : AGENT, SALARIE, etc.
    private String region;      // région géographique
    private String etat;        // EN_ATTENTE, ACCEPTE, REFUSE

    @ManyToOne
    @JoinColumn(name = "challenge_id")
    @JsonBackReference
    private Challenge challenge;
}
