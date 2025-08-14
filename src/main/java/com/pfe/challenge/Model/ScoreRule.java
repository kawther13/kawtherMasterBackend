package com.pfe.challenge.Model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScoreRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double revenu;       // si typeScore = "revenu"
    private Integer point;

    @ManyToOne
    @JoinColumn(name = "challenge_id")
@JsonBackReference
    private Challenge challenge;

    @ManyToOne
    @JoinColumn(name = "type_score_id", nullable = false)
    private TypeScore typeScore;

    @ManyToOne
    @JoinColumn(name = "type_contrat_id")
    private TypeContrat typeContrat; // ⬅️ relation dynamique

    @ManyToOne(fetch = FetchType.EAGER) // ✅ Charger directement pour éviter null
    @JoinColumn(name = "pack_id")
    private Pack pack; // ⬅️ relation dynamique
}
