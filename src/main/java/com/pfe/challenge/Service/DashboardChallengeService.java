package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Classement;

import java.util.List;
import java.util.Map;

public interface DashboardChallengeService {
    public Map<String, Object> getParticipationStats(Long challengeId);
    public Map<String, Object> getRevenuEtContrats(Long challengeId);
    public Map<String, Double> getRevenueByProduitForChallenge(Long challengeId);
    public List<Classement> getTopNByChallengeAndRole(Long challengeId, String role, int n);
}
