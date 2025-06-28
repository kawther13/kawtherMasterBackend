package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Participant;
import com.pfe.challenge.Model.Participation;
import com.pfe.challenge.Repository.ParticipantRepository;
import com.pfe.challenge.Repository.ParticipationRepository;
import com.pfe.challenge.Service.ParticipantService;
import com.pfe.challenge.Service.implimentation.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/Participant")
@CrossOrigin(origins = "http://localhost:4200")
public class PartcipantControllor {
    @Autowired
    private ParticipantService participantService;

    @Autowired
    private NotificationService notificationService;
    @Autowired
    private ParticipantRepository participantRepository;
    @PostMapping
    public ResponseEntity<Participant> ajouterAgent(@RequestBody Participant P) {
        Participant nouveau = participantService.ajouterparticipant(P);
        return ResponseEntity.ok(nouveau);
    }

    @GetMapping("/accept/{id}")
    public ResponseEntity<String> accepterParticipant(@PathVariable Long id) {
        Optional<Participant> optional = participantRepository.findById(id);

        if (optional.isPresent()) {
            Participant participant = optional.get();
            participant.setEtat("ACCEPTE");
            participantRepository.save(participant);

            // 🚀 Notifier l’admin (exemple : envoyer un mail à l’admin)
            String sujet = "Un participant a accepté son inscription";
            String contenu = "Le participant " + participant.getNom() + " a accepté son inscription.";
            notificationService.envoyerMailauth("kawtherammar50@gmail.com", sujet, contenu);

            return ResponseEntity.ok("Merci, votre inscription est confirmée !");
        } else {
            return ResponseEntity.badRequest().body("Participant non trouvé.");
        }
    }


    @GetMapping
    public ResponseEntity<List<Participant>> getAllParticipants() {
        List<Participant> participants = participantRepository.findAll();
        return ResponseEntity.ok(participants);
    }



}
