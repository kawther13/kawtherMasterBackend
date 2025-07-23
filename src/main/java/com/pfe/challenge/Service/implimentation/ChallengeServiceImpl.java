package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.Concerner;
import com.pfe.challenge.Model.Participant;
import com.pfe.challenge.Model.Participation;
import com.pfe.challenge.Repository.ChallengeRepository;
import com.pfe.challenge.Repository.ConcernerRepository;
import com.pfe.challenge.Repository.ParticipantRepository;
import com.pfe.challenge.Repository.ParticipationRepository;
import com.pfe.challenge.Service.ChallengeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ChallengeServiceImpl  implements ChallengeService {
    @Autowired
    private ChallengeRepository challengeRepository;
    @Autowired
    private ConcernerRepository concernerRepository;
    @Autowired
    private ParticipantRepository participantRepository ;
    @Autowired
    private ParticipationRepository participationRepository;
    @Override
    public Challenge saveChallenge(Challenge challenge) {

        // Attacher les Concerner existants (par ID)
        List<Concerner> attachedConcerners = challenge.getConcerners().stream()
                .map(c -> concernerRepository.findById(c.getId())
                        .orElseThrow(() -> new RuntimeException("Concerner introuvable avec ID: " + c.getId())))
                .collect(Collectors.toList());
        challenge.setConcerners(attachedConcerners);

        // ✅ Étape 1 : sauvegarder le challenge en premier
        Challenge savedChallenge = challengeRepository.save(challenge);

        // Extraire les rôles concernés
        List<String> roles = savedChallenge.getConcerners().stream()
                .map(Concerner::getName)
                .distinct()
                .toList();

        // ✅ Étape 2 : Créer les participations avec le challenge déjà sauvegardé
        for (String role : roles) {
            List<Participant> participants = participantRepository.findByRole(role);
            for (Participant p : participants) {
                Participation participation = new Participation();
                participation.setCodePar(p.getCodePar());
                participation.setNom(p.getNom());
                participation.setEmail(p.getEmail());
                participation.setRole(p.getRole());
                participation.setRegion(p.getRegion().getName());
                participation.setChallenge(savedChallenge); // ✅ challenge maintenant persisté
                participation.setEtat("EN_ATTENTE");

                participationRepository.save(participation);
            }
        }

        return savedChallenge;
    }




    @Override
    public Page<Challenge> getAllChallenges(Pageable pageable) {
        return challengeRepository.findAll(pageable);
    }

    @Override
    public Optional<Challenge> getChallengeById(Long id) {
        return challengeRepository.findById(id);
    }

    @Override
    public Challenge updateChallenge(Long id, Challenge challenge) {
        Optional<Challenge> existing = challengeRepository.findById(id);
        if (existing.isPresent()) {
            Challenge toUpdate = existing.get();
            toUpdate.setName(challenge.getName());
            toUpdate.setDateDebut(challenge.getDateDebut());
            toUpdate.setDateFin(challenge.getDateFin());
            toUpdate.setDescription(challenge.getDescription());

            return challengeRepository.save(toUpdate);
        } else {
            throw new RuntimeException("Challenge not found with id " + id);
        }
    }

    @Override
    public void deleteChallenge(Long id) {
        challengeRepository.deleteById(id);
    }
}


