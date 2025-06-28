package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Agence;
import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.Concerner;
import com.pfe.challenge.Model.Participation;
import com.pfe.challenge.Repository.AgenceRepository;
import com.pfe.challenge.Repository.ParticipationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationService {

    @Autowired
    private AgenceRepository agenceRepository;
    @Autowired
    private ParticipationRepository participationRepository;
    @Autowired
    private JavaMailSender mailSender;

    public void notifyUsersOfNewChallenge(Challenge challenge) {
        if (challenge.getConcerners() == null || challenge.getConcerners().isEmpty()) {
            System.out.println("🚫 Aucun Concerner !");
            return;
        }

        // Obtenir tous les rôles concernés (AGENT, COMMERCANT, etc.)
        List<String> roles = challenge.getConcerners().stream()
                .map(Concerner::getName)
                .distinct()
                .toList();

        for (String role : roles) {
            // Récupérer les agences selon le rôle
            List<Agence> agences = agenceRepository.findByTypeAgence(role);

            if (agences.isEmpty()) {
                System.out.println("❗ Aucune agence trouvée pour le rôle : " + role);
                continue;
            }

            for (Agence agence : agences) {
                // 🔐 Vérifier s’il existe déjà un participant (évite doublons)
                boolean exists = participationRepository.existsByCodeAgenceAndChallenge(agence.getCodeAgence(), challenge);
                if (exists) {
                    System.out.println("⏭ Participant déjà enregistré pour agence : " + agence.getNom());
                    continue;
                }

                // ✅ Créer un participant (copie des données agence)
                Participation participant = new Participation();
                participant.setCodeAgence(agence.getCodeAgence());
                participant.setNom(agence.getNom());
                participant.setEmail(agence.getMail());
                participant.setTypeAgence(agence.getTypeAgence());
                participant.setEtat("EN_ATTENTE");
                participant.setChallenge(challenge);
                if (agence.getRegion() != null) {
                    participant.setRegion(agence.getRegion().getName()); // ou .getName() selon ton modèle
                } else {
                    participant.setRegion("INCONNUE");
                }
                participationRepository.save(participant);

                // 📩 Envoi d’un mail d’acceptation
                String lien = "http://localhost:8088/participations/accept1/" + participant.getId();
                String sujet = "🎯 Invitation à participer au challenge : " + challenge.getName();
                String message = "Bonjour " + participant.getNom() + ",\n\n" +
                        "Vous êtes invité à participer au challenge suivant :\n" +
                        "📌 " + challenge.getName() + "\n" +
                        "📅 Du " + challenge.getDateDebut() + " au " + challenge.getDateFin() + "\n\n" +
                        "👉 Pour accepter, cliquez sur ce lien : " + lien + "\n\n" +
                        "Merci et bonne chance !\nL'équipe Commerciale.";

                envoyerMail(participant.getEmail(), sujet, message);
            }
        }
    }


    public void envoyerMail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("kawtherammar50@gmail.com");
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            mailSender.send(message);

            System.out.println("✅ Mail envoyé à : " + to);

        } catch (Exception e) {
            System.out.println("❌ Erreur lors de l'envoi du mail : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void envoyerMailauth(String to, String sujet, String contenu) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("kawtherammar50@gmail.com"); // expéditeur
        message.setTo(to);
        message.setSubject(sujet);
        message.setText(contenu);

        mailSender.send(message);
    }
}