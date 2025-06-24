package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.ScoreRule;
import com.pfe.challenge.Repository.ScoreRuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public interface ScoreRuleServiceImpl  implements ScoreRuleService {
    @Autowired
    private ScoreRuleRepository scoreRuleRepository;

    @Override
    public ScoreRule save(ScoreRule scoreRule) {
        // Valider la cohérence
        switch (scoreRule.getTypeScore()) {
            case "pack":
                scoreRule.setRevenu(null);
                scoreRule.setTypeContrat(null);
                break;
            case "revenu":
                scoreRule.setPack(null);
                scoreRule.setTypeContrat(null);
                break;
            case "typeContrat":
                scoreRule.setPack(null);
                scoreRule.setRevenu(null);
                break;
            default:
                throw new IllegalArgumentException("Type de score invalide : " + scoreRule.getTypeScore());
        }
        return scoreRuleRepository.save(scoreRule);
    }

    @Override
    public List<ScoreRule> findAll() {
        return scoreRuleRepository.findAll();
    }

    @Override
    public ScoreRule findById(Long id) {
        return scoreRuleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ScoreRule non trouvé pour id : " + id));
    }

    @Override
    public ScoreRule update(Long id, ScoreRule scoreRule) {
        ScoreRule existing = findById(id);
        existing.setTypeScore(scoreRule.getTypeScore());
        existing.setPack(scoreRule.getPack());
        existing.setRevenu(scoreRule.getRevenu());
        existing.setTypeContrat(scoreRule.getTypeContrat());
        existing.setPoint(scoreRule.getPoint());
        return save(existing);
    }

    @Override
    public void delete(Long id) {
        scoreRuleRepository.deleteById(id);
    }
}