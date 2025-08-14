package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Challenge;

import java.util.List;
import java.util.Map;

public interface DashbordParticipantService {
    public Map<String, Long> getStatsByCodePar(String codePar);
    public List<Challenge> getChallengesEnAttente(String codePar);
    public List<Challenge> getChallengesAcceptees(String codePar);
    public List<Map<String, Object>> getProductsByParticipant(String codePar);
    public Map<String, Object> getStatsByParticipant(String codePar);
    public List<Map<String, Object>> getRevenuParProduitParSemaine(String codePar);
    public List<Challenge> getChallengesByParticipantAndEtat(String codePar, String etat);
}
