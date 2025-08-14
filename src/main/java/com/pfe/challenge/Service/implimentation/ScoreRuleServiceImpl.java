package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.ScoreRule;
import com.pfe.challenge.Model.TypeScore;
import com.pfe.challenge.Repository.ChallengeRepository;
import com.pfe.challenge.Repository.ScoreRuleRepository;
import com.pfe.challenge.Repository.TypeScoreRepository;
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
    @Autowired
    private TypeScoreRepository typeScoreRepository;

    @Override
    public ScoreRule save(ScoreRule scoreRule) {
        // 0️⃣ Vérification de présence de TypeScore
        if (scoreRule.getTypeScore() == null || scoreRule.getTypeScore().getId() == null) {
            throw new IllegalArgumentException("TypeScore ID est requis");
        }

        // ✅ 1. Charger le TypeScore complet depuis la base
        TypeScore typeScore = typeScoreRepository.findById(scoreRule.getTypeScore().getId())
                .orElseThrow(() -> new RuntimeException("TypeScore non trouvé"));

        // ✅ 2. Réassigner l'objet complet
        scoreRule.setTypeScore(typeScore);

        // ✅ 3. Lire le libellé maintenant sans risque
        String type = typeScore.getLibelle().toLowerCase();

        // ✅ 4. Appliquer la logique métier en fonction du type de score
        switch (type) {
            case "pack":
                scoreRule.setRevenu(null);
                scoreRule.setTypeContrat(null);
                break;
            case "revenu":
                scoreRule.setPack(null);
                scoreRule.setTypeContrat(null);
                break;
            case "typecontrat":
                scoreRule.setPack(null);
                scoreRule.setRevenu(null);
                break;
            default:
                throw new IllegalArgumentException("Type de score invalide : " + type);
        }

        // ✅ 5. Charger Challenge (id obligatoire)
        if (scoreRule.getChallenge() == null || scoreRule.getChallenge().getId() == null) {
            throw new IllegalArgumentException("Challenge ID est requis");
        }

        Challenge challenge = challengeRepository.findById(scoreRule.getChallenge().getId())
                .orElseThrow(() -> new RuntimeException("Challenge non trouvé"));

        scoreRule.setChallenge(challenge);

        // ✅ 6. Sauvegarder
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
        // 1️⃣ Vérifier et récupérer la ScoreRule existante
        ScoreRule existing = findById(id);

        // 2️⃣ Recharger le TypeScore complet (avec libellé)
        if (scoreRule.getTypeScore() == null || scoreRule.getTypeScore().getId() == null) {
            throw new IllegalArgumentException("TypeScore ID est requis");
        }

        TypeScore typeScore = typeScoreRepository.findById(scoreRule.getTypeScore().getId())
                .orElseThrow(() -> new RuntimeException("TypeScore introuvable avec id : " + scoreRule.getTypeScore().getId()));

        // 3️⃣ Recharger le Challenge (obligatoire aussi)
        if (scoreRule.getChallenge() == null || scoreRule.getChallenge().getId() == null) {
            throw new IllegalArgumentException("Challenge ID est requis");
        }

        Challenge challenge = challengeRepository.findById(scoreRule.getChallenge().getId())
                .orElseThrow(() -> new RuntimeException("Challenge non trouvé avec id : " + scoreRule.getChallenge().getId()));

        // 4️⃣ Mettre à jour tous les champs nécessaires
        existing.setTypeScore(typeScore);
        existing.setChallenge(challenge);
        existing.setPack(scoreRule.getPack());
        existing.setRevenu(scoreRule.getRevenu());
        existing.setTypeContrat(scoreRule.getTypeContrat());
        existing.setPoint(scoreRule.getPoint());

        // 5️⃣ Réutiliser la méthode save qui contient déjà la logique métier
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