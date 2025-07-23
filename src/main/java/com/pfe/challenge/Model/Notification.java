package com.pfe.challenge.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    @Id
    @GeneratedValue
    private Long id;

    private String titre;
    private String message;
    private boolean vue = false;
    private String type; // CHALLENGE_INVITATION
    private String etatReponse; // EN_ATTENTE / ACCEPTE / REFUSE
    private LocalDateTime date;
    private Long challengeId;

    @ManyToOne
    private Participation destinataire;
}

