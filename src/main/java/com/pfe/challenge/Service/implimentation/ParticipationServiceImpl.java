package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Participation;
import com.pfe.challenge.Repository.ParticipationRepository;
import com.pfe.challenge.Service.ParticipantService;
import com.pfe.challenge.Service.ParticipationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ParticipationServiceImpl implements ParticipationService {
    @Autowired
    private ParticipationRepository participantRepository;

    @Override
    // ✅ Récupérer les AGENTS acceptés pour un challenge
    public List<Participation> getAgentsAcceptes(Long challengeId) {
        return participantRepository.findByChallengeIdAndEtat(challengeId, "ACCEPTE")
                .stream()
                .filter(p -> "AGENT".equalsIgnoreCase(p.getTypeAgence()))
                .collect(Collectors.toList());
    }

    @Override
    // ✅ Récupérer les COMMERCANTS acceptés pour un challenge
    public List<Participation> getCommercantsAcceptes(Long challengeId) {
        return participantRepository.findByChallengeIdAndEtat(challengeId, "ACCEPTE")
                .stream()
                .filter(p -> "COMMERCANT".equalsIgnoreCase(p.getTypeAgence()))
                .collect(Collectors.toList());
    }
    @Override
    // ✅ Récupérer tous les participants acceptés, groupés par région
    public Map<String, List<Participation>> getParticipantsGroupesParRegion(Long challengeId) {
        return participantRepository.findByChallengeIdAndEtat(challengeId, "ACCEPTE")
                .stream()
                .filter(p -> p.getRegion() != null)
                .collect(Collectors.groupingBy(Participation::getRegion));
    }

    // (Facultatif) si tu veux aussi tous les participants acceptés sans filtrer
    public List<Participation> getAllParticipantsAcceptes(Long challengeId) {
        return participantRepository.findByChallengeIdAndEtat(challengeId, "ACCEPTE");
    }

}
