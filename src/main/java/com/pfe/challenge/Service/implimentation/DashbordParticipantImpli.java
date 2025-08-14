package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Repository.ParticipationRepository;
import com.pfe.challenge.Repository.SaleTransactionsRepository;
import com.pfe.challenge.Service.DashbordParticipantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class DashbordParticipantImpli implements DashbordParticipantService {
    @Autowired
    private ParticipationRepository participationRepository ;
    @Autowired
    private SaleTransactionsRepository repository;

    @Override
    // nbr de  challnges participer refuse, et rest en attente
    public Map<String, Long> getStatsByCodePar(String codePar) {
        Map<String, Long> stats = new HashMap<>();
        stats.put("accepte", participationRepository.countByCodeParAndEtat(codePar, "ACCEPTE"));
        stats.put("refuse", participationRepository.countByCodeParAndEtat(codePar, "REFUSE"));
        stats.put("enAttente", participationRepository.countByCodeParAndEtat(codePar, "EN_ATTENTE"));
        return stats;
    }
@Override
    public List<Challenge> getChallengesEnAttente(String codePar) {
        return participationRepository.findChallengesByCodeParAndEtat(codePar, "EN_ATTENTE");
    }
    @Override
    public List<Challenge> getChallengesAcceptees(String codePar) {
        return participationRepository.findChallengesByCodeParAndEtat(codePar, "ACCEPTE");
    }
    @Override
    public List<Map<String, Object>> getProductsByParticipant(String codePar) {
        return repository.findProductsByParticipant(codePar);
    }

@Override
    public Map<String, Object> getStatsByParticipant(String codePar) {
        return repository.findContratsEtRevenuByParticipant(codePar);
    }
@Override
    public List<Map<String, Object>> getRevenuParProduitParSemaine(String codePar) {
        return repository.findRevenuParProduitParSemaine(codePar);
    }
@Override
    public List<Challenge> getChallengesByParticipantAndEtat(String codePar, String etat) {
        return participationRepository.findChallengesByParticipantAndEtat(codePar, etat);
    }
}
