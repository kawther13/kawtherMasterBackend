package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Condition;

import java.util.List;

public interface ConditionService {
    public Condition saveCondition(Condition conditionPayload);
    public List<Condition> getAllConditions();
    List<Condition> getConditionsByChallenge(Long challengeId);

    void deleteCondition(Long conditionId);

    Condition updateCondition(Long conditionId, Condition conditionDetails);
}
