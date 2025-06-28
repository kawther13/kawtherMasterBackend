package com.pfe.challenge.Service;


import com.pfe.challenge.Model.ConditionGain;

import java.util.List;

public interface ConditionGainService {

    ConditionGain addConditionGain(Long challengeId, ConditionGain conditionGain);
    ConditionGain updateConditionGain(Long id, ConditionGain conditionGain);
    void deleteConditionGain(Long id);
    List<ConditionGain> getConditionGainsByChallenge(Long challengeId);
}
