package com.pfe.challenge.Service;


import com.pfe.challenge.Model.ScoreRule;

import java.util.List;

public interface ScoreRuleService {
    ScoreRule save(ScoreRule scoreRule);

    List<ScoreRule> findAll();

    ScoreRule findById(Long id);

    ScoreRule update(Long id, ScoreRule scoreRule);

    void delete(Long id);
    List<ScoreRule> getByChallenge(Long challengeId);

}
