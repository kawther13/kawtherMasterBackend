package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Challenge;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface DashboardService {
    public Map<String, Object> getStatsByChallengeName(String challengeName);
    public Map<String, Double> getRevenuParRegionChef(String challengeName);


    public List<Map<String, Object>> getStatistiquesParChallenge(Long codePar);
    public List<Challenge> getChallengeEnCours();
    public List<Map<String, Object>> getRevenuTotalParChallengeEnCours();
}
