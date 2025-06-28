package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Participation;

import java.util.List;
import java.util.Map;

public interface ParticipationService {
    public List<Participation> getAgentsAcceptes(Long challengeId);
    public List<Participation> getCommercantsAcceptes(Long challengeId);
    public Map<String, List<Participation>> getParticipantsGroupesParRegion(Long challengeId);
}
