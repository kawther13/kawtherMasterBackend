package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.Participation;
import com.pfe.challenge.Repository.ChallengeRepository;
import com.pfe.challenge.Repository.ParticipationRepository;
import com.pfe.challenge.Service.ChallengeService;
import com.pfe.challenge.Service.ParticipationService;
import com.pfe.challenge.Service.implimentation.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;


@RestController
@RequestMapping("/participations")
@CrossOrigin(origins = "http://localhost:4200")
public class ParticipationController {
    @Autowired
    private ChallengeRepository challengerepo;
    @Autowired
    private ParticipationService participationService;
    @Autowired
    private NotificationService notificationService;

    @GetMapping("/agents/{name}")
    public List<Participation> getAgents(@PathVariable String name) {
        Optional<Challenge> challenge = challengerepo.findByName(name);
        return participationService.getAgentsAcceptes(challenge.get().getId());
    }
    @GetMapping("/commercants/{name}")
    public List<Participation> getCommercants(@PathVariable String name) {
        Optional<Challenge> challenge = challengerepo.findByName(name);
        return participationService.getCommercantsAcceptes(challenge.get().getId());

    }
    @GetMapping("/regions/{name}")
    public Map<String, List<Participation>> getParRegion(@PathVariable String name) {
        Optional<Challenge> challenge = challengerepo.findByName(name);
        return participationService.getParticipantsGroupesParRegion(challenge.get().getId());
    }



    @Autowired
    private ParticipationRepository participationRepository;


    @GetMapping("/accept1/{id}")
    public ResponseEntity<String> accepterParticipant1(@PathVariable Long id) {
        Optional<Participation> optional = participationRepository.findById(id);

        if (optional.isPresent()) {
            Participation participant = optional.get();
            participant.setEtat("ACCEPTE");
            participationRepository.save(participant);

            String sujet = "✅ Acceptation Challenge";
            String contenu = "L’agence " + participant.getNom() + " a accepté le challenge : " +
                    participant.getChallenge().getName();

            // 🔔 Notifier l'admin
            notificationService.envoyerMailauth("kawtherammar50@gmail.com", sujet, contenu);

            return ResponseEntity.ok("Merci, votre inscription est confirmée !");
        } else {
            return ResponseEntity.badRequest().body("Participant1 non trouvé.");
        }
    }
}
