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
    public ResponseEntity<Participant> ajouterPartcipant(@RequestBody Participant P) {
        Participant nouveau = participantService.ajouterparticipant(P);
        return ResponseEntity.ok(nouveau);
    }

    @GetMapping("/accept/{id}")
    public ResponseEntity<String> accepterParticipant(@PathVariable Long id) {
        return participantService.accepterParticipant(id);
    }


    @GetMapping
    public ResponseEntity<List<Participant>> getAllParticipants() {
        return ResponseEntity.ok(participantService.getAllParticipants());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Participant> updateParticipant(@PathVariable Long id, @RequestBody Participant updated) {
        return participantService.updateParticipant(id, updated);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParticipant(@PathVariable Long id) {
        participantService.deleteParticipant(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Participant> getParticipantById(@PathVariable Long id) {
        return ResponseEntity.ok(participantService.getParticipantById(id));
    }
}
