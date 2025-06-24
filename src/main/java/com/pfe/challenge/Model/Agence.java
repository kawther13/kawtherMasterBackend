package com.pfe.challenge.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data // Lombok : getters/setters/toString
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "agence",
        uniqueConstraints = {@UniqueConstraint(columnNames = "codeAgence")}
)
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private int codeAgence;   // correspond à "Code_Agence"

    private String mail;      // correspond à "Mail" (si c’est une adresse mail, sinon adapte le type)

    private String typeAgence; // correspond à "Type_Agence"

    private String nom;

    @ManyToOne
    @JoinColumn(name = "region_id") // clé étrangère
    @JsonBackReference
    private Region region;

    public void setRegion(Region region) {
        this.region = region;
    }
}
