package com.pfe.challenge.Service;

import com.pfe.challenge.Model.StatistiqueParticipant;

import java.util.List;
import java.util.Map;

public interface ChallengeStatistiqueService {
    public Map<String, List<StatistiqueParticipant>> calculerStatistiques(String challengeName);
}
