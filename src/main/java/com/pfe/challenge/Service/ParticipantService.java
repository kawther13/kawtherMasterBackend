package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Participant;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ParticipantService {
    public Participant ajouterparticipant(Participant P);
    public ResponseEntity<String> accepterParticipant(Long id);
    public List<Participant> getAllParticipants();
    public ResponseEntity<Participant> updateParticipant(Long id, Participant updated);
    public void deleteParticipant(Long id);
    public Participant getParticipantById(Long id);
}
