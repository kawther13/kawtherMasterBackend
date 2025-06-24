package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Agence;
import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.Concerner;
import com.pfe.challenge.Repository.AgenceRepository;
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
    private JavaMailSender mailSender;

    public void notifyUsersOfNewChallenge(Challenge challenge) {
        // Vérifie qu'il y a bien des Concerners liés au Challenge
        if (challenge.getConcerners() == null || challenge.getConcerners().isEmpty()) {
            System.out.println("🚫 Aucun Concerner pour ce Challenge !");
            return;
        }

        // Liste des rôles (AGENT, COMMERCANT)
        List<String> roles = challenge.getConcerners()
                .stream()
                .map(Concerner::getName)
                .distinct()
                .toList();

        // Pour chaque rôle : récupérer les Agences et envoyer
        for (String role : roles) {
            List<Agence> agences = agenceRepository.findByTypeAgence(role);

            if (agences.isEmpty()) {
                System.out.println("🚫 Aucun Agence trouvé pour le rôle : " + role);
            }

            for (Agence agence : agences) {
                envoyerMail(
                        agence.getMail(),
                        " Lancement officiel du Challenge",
                        "Bonjour à toutes et à tous, " + agence.getNom() + ", Nous avons le plaisir de vous informer que le challenge est officiellement lancé !"
                                +"  \n"
                                +"\uD83D\uDCC5 Date de début :"+challenge.getDateDebut()+"  \n"+"\uD83D\uDD52 Date de fin :"+challenge.getDateFin()+" \n "+
                                "Nous comptons sur votre implication et votre enthousiasme pour faire de ce challenge une réussite collective.\n" +
                                "\n" +
                                "\n" +
                                "Bonne chance à toutes et à tous !\n" +
                                "\n" +
                                "Bien cordialement,\n" +
                                "L’équipe Commercial"
                );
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