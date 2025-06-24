package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.ScoreRule;
import com.pfe.challenge.Repository.ChallengeRepository;
import com.pfe.challenge.Repository.ScoreRuleRepository;
import com.pfe.challenge.Service.ScoreRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScoreRuleServiceImpl  implements ScoreRuleService {
    @Autowired
    private ScoreRuleRepository scoreRuleRepository;
    @Autowired
    private ChallengeRepository challengeRepository;

    @Override
    public ScoreRule save(ScoreRule scoreRule) {

        // 1️⃣ Valider la cohérence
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

        // 2️⃣ Vérifier que challenge est bien présent (via son id seulement)
        if (scoreRule.getChallenge() == null || scoreRule.getChallenge().getId() == null) {
            throw new IllegalArgumentException("Challenge ID est requis");
        }

        // 3️⃣ Récupérer le Challenge complet
        Challenge challenge = challengeRepository.findById(scoreRule.getChallenge().getId())
                .orElseThrow(() -> new RuntimeException("Challenge non trouvé"));

        // 4️⃣ L’attacher correctement
        scoreRule.setChallenge(challenge);

        // 5️⃣ Sauvegarder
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
    @Override
    public List<ScoreRule> getByChallenge(Long challengeId) {
        return scoreRuleRepository.findByChallengeId(challengeId);
    }

}