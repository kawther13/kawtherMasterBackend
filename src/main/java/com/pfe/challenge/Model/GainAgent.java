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
public class GainAgent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nameSale;   // ou nom du gagnant
    private String nomRegion;
    private Integer rang;
    private Integer score;
    private Double montantGain;

    @ManyToOne
    @JsonBackReference
    private Challenge challenge;
}
