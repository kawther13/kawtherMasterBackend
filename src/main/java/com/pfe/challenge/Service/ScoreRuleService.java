package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.ScoreRule;

import java.util.List;

public interface ScoreRuleRepository {
    ScoreRule save(ScoreRule scoreRule);

    List<ScoreRule> findAll();

    ScoreRule findById(Long id);

    ScoreRule update(Long id, ScoreRule scoreRule);

    void delete(Long id);
}
