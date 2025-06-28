package com.pfe.challenge.Model;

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

    private int codeAgence;     // pris depuis Agence
    private String nom;         // nom agence
    private String email;       // mail agence
    private String region;
    private String typeAgence;  // "AGENT", "COMMERCANT", etc.
    private String etat = "EN_ATTENTE"; // EN_ATTENTE ou ACCEPTE

    @ManyToOne
    private Challenge challenge;
}
