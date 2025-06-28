package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Participant;
import com.pfe.challenge.Model.User;
import com.pfe.challenge.Repository.ParticipantRepository;
import com.pfe.challenge.Repository.UserRepository;
import com.pfe.challenge.Service.AuthService;
import com.pfe.challenge.Service.ParticipantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ParticipantServiceImpl implements ParticipantService {

    @Autowired
   private ParticipantRepository participantRepository;
    @Autowired
    private NotificationService notificationService;
    @Autowired
    private UserRepository userRepository ;
    @Autowired
    private AuthService authService ;
    @Override
    public Participant ajouterparticipant(Participant P){
        P.setEtat("EN_ATTENTE");
        // 1️⃣ Sauvegarder l’agent
        Participant savedP = participantRepository.save(P);

        // 2️⃣ Créer un User pour authentification
        User user = new User();
        user.setUsername(savedP.getEmail());
        user.setPassword(savedP.getMotDePasse()); // ⚠️ encode si tu utilises Spring Security
        user.setRole(P.getRole());

        System.out.println("yser:"+user);

        authService.register(user);
        String acceptUrl = "http://localhost:8088/Participant/accept/" + savedP.getId();
        // 3️⃣ Envoyer un mail à l’agent
        String sujet = "Bienvenue";
        String contenu = "Bonjour " + savedP.getNom()+"\n " +"voici votre Login :"+savedP.getEmail()+"\n "+
                ", votre mot de passe est : " + savedP.getMotDePasse()+"\n "
                + "Cliquez sur le lien suivant pour accepter votre inscription : \n"
                + acceptUrl + "\n\n"
                + "Merci.";
        notificationService.envoyerMailauth(savedP.getEmail(), sujet, contenu);




        return savedP;

    }
}
