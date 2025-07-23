package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Participant;
import com.pfe.challenge.Model.User;
import com.pfe.challenge.Repository.ParticipantRepository;
import com.pfe.challenge.Repository.UserRepository;
import com.pfe.challenge.Service.AuthService;
import com.pfe.challenge.Service.ParticipantService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    @Override
    public ResponseEntity<String> accepterParticipant(Long id) {
        Optional<Participant> optional = participantRepository.findById(id);

        if (optional.isPresent()) {
            Participant participant = optional.get();
            participant.setEtat("ACCEPTE");
            participantRepository.save(participant);

            // Envoi de notification à l’admin
            String sujet = "Un participant a accepté son inscription";
            String contenu = "Le participant " + participant.getNom() + " a accepté son inscription.";
            notificationService.envoyerMailauth("kawtherammar50@gmail.com", sujet, contenu);

            return ResponseEntity.ok("✅ Merci, votre inscription est confirmée !");
        } else {
            return ResponseEntity.badRequest().body("❌ Participant non trouvé.");
        }
    }
    @Override
    public List<Participant> getAllParticipants() {
        return participantRepository.findAll();
    }
    @Override
    public ResponseEntity<Participant> updateParticipant(Long id, Participant updated) {
        Optional<Participant> opt = participantRepository.findById(id);

        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Participant existing = opt.get();

        existing.setCodePar(updated.getCodePar());
        existing.setMatricule(updated.getMatricule());
        existing.setNom(updated.getNom());
        existing.setEmail(updated.getEmail());
        existing.setMotDePasse(updated.getMotDePasse());
        existing.setRole(updated.getRole());
        existing.setAgence(updated.getAgence());
        existing.setRegion(updated.getRegion()); // ⚠️ relation persistée

        participantRepository.save(existing);
        return ResponseEntity.ok(existing);
    }
    @Override
    public void deleteParticipant(Long id) {
        if (!participantRepository.existsById(id)) {
            throw new EntityNotFoundException("Participant avec l'id " + id + " non trouvé");
        }
        participantRepository.deleteById(id);
    }
    @Override
    public Participant getParticipantById(Long id) {
        return participantRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Participant non trouvé avec id = " + id));
    }
}
