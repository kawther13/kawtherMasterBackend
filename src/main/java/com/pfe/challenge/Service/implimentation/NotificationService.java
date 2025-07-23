package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.*;
import com.pfe.challenge.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationService {

    @Autowired
    private AgenceRepository agenceRepository;
    @Autowired
    private ParticipationRepository participationRepository;
    @Autowired private NotificationRepository notificationRepository ;
    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private ChallengeRepository challengeRepository;
   @Autowired
   ParticipantRepository participantRepository ;
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    @Autowired
    private ClassementRepository classementRepository;

    public void notifyUsersOfNewChallenge(Long challengeId, String titre, String message1) {
        // Vérifier l'existence du challenge
        Challenge challenge = challengeRepository.findById(challengeId)
                .orElseThrow(() -> new RuntimeException("Challenge introuvable"));




        // Récupérer tous les participants du challenge
        List<Participation> participants = participationRepository.findByChallengeId(challengeId);
        if (participants.isEmpty()) {
            throw new RuntimeException("Aucun participant trouvé pour ce challenge");
        }




            for (Participation p : participants) {
                // Vérifier si une participation existe déjà
              /*  boolean exists = participationRepository.existsByCodeParAndChallenge(p.getCodePar(), challenge);
                if (exists) {
                    System.out.println("⏭ Déjà invité : " + p.getNom());
                    continue;
                }*/





                // ✅ Envoi de mail (si besoin)
                String lien = "http://localhost:8088/participations/accept1/" + p.getId();
                String sujet = "🎯 Invitation à participer au challenge : " + challenge.getName();
                String message = "Bonjour " + p.getNom() + ",\n\n" +
                        "Vous êtes invité à participer au challenge :\n" +
                        "📌 " + challenge.getName() + "\n" +
                        "📅 Du " + challenge.getDateDebut() + " au " + challenge.getDateFin() + "\n\n" +
                        "👉 Cliquez ici pour accepter : " + lien + "\n\n" +
                        "Bonne chance !\nL'équipe Commerciale.";

                envoyerMail(p.getEmail(), sujet, message);
                // 🔔 Envoi WebSocket temps réel
                envoyerNotificationTempsReel(p, challenge, titre,  message1);
            }
        }






    /**
     * Envoie une notification WebSocket à un participant via son ID de participation.
     */


    public void envoyerNotificationTempsReel(Participation participant, Challenge challenge,String titre, String message) {
        Notification notif = new Notification();
        notif.setTitre(titre);
        notif.setMessage(message);
        notif.setMessage("Le challenge " + challenge.getName() + " vient d’être lancé !");
        notif.setType("CHALLENGE_INVITATION");
        notif.setEtatReponse("EN_ATTENTE");
        notif.setVue(false);
        notif.setDate(LocalDateTime.now());
        notif.setChallengeId(challenge.getId());
        notif.setDestinataire(participant);

        notificationRepository.save(notif);

        // 🔔 Envoi vers topic spécifique au participant
        messagingTemplate.convertAndSend(
                "/topic/notifications/" + participant.getCodePar(),
                notif
        );

        System.out.println("📡 Notification WebSocket envoyée à : " + participant.getCodePar());
    }


    /**
     * Gère la réponse du participant à une notification (ACCEPTE / REFUSE).
     */
    public void traiterReponse(Long notificationId, String reponse) {
        // Récupérer la notification
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification introuvable"));

        // Mettre à jour l'état de la notification
        String etatReponse = reponse.equalsIgnoreCase("ACCEPTER") ? "ACCEPTE" : "REFUSE";
        notification.setEtatReponse(etatReponse);
        notification.setVue(true);
        notificationRepository.save(notification);

        // Mettre à jour l'état de la participation
        Participation participation = notification.getDestinataire();
        participation.setEtat(etatReponse);
        participationRepository.save(participation);

        // Envoyer une confirmation via WebSocket
        messagingTemplate.convertAndSend("/topic/notifications/" + participation.getId(), notification);


        System.out.println("📨 Réponse enregistrée : " + participation.getNom() + " -> " + etatReponse);
    }


    /**
     * Envoie un email simple.
     */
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
    /**
     envoi mail de classement
     * **/

    public void envoyerClassement(Classement classement) {
        String subject = "📊 Résultats du challenge - " + classement.getChallengeId();
        String contenu = String.format(
                "Bonjour %s,\n\nVoici vos résultats pour le challenge '%s' :\n" +
                        "➡ Rang : %d\n" +
                        "💰 Revenu acquis : %.2f TND\n\n" +
                        "Merci de votre participation.\nL’équipe STAR",
                classement.getNom(),
                classement.getChallengeId(),
                classement.getRang(),
                classement.getTotalPrime()
        );

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(classement.getEmail());
        message.setSubject(subject);
        message.setText(contenu);

        mailSender.send(message);
    }

    public void envoyerEmailsClassement() {
        List<Classement> classements = classementRepository.findAll();

        for (Classement c : classements) {
            if (c.getEmail() != null && !c.getEmail().isBlank()) {
                envoyerClassement(c);
            }
        }
    }

    /*****     auto         ******/
}