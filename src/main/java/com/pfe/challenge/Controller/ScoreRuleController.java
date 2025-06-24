package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.ScoreRule;
import com.pfe.challenge.Repository.ChallengeRepository;
import com.pfe.challenge.Service.ScoreRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scoreRules")
@CrossOrigin(origins = "http://localhost:4200")
public class ScoreRuleController {

    @Autowired
    private ScoreRuleService scoreRuleService;
    @Autowired
    private ChallengeRepository challengeRepository;
    @PostMapping("/{challengeId}")
    public ScoreRule create(@PathVariable Long challengeId, @RequestBody ScoreRule scoreRule) {
        Challenge challenge = challengeRepository.findById(challengeId)
                .orElseThrow(() -> new IllegalArgumentException("Challenge ID est requis"));
        scoreRule.setChallenge(challenge);
        return scoreRuleService.save(scoreRule);
    }


    @GetMapping
    public List<ScoreRule> getAll() {
        return scoreRuleService.findAll();
    }

    @GetMapping("/{id}")
    public ScoreRule getById(@PathVariable Long id) {
        return scoreRuleService.findById(id);
    }

    @PutMapping("/{id}")
    public ScoreRule update(@PathVariable Long id, @RequestBody ScoreRule scoreRule) {
        return scoreRuleService.update(id, scoreRule);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        scoreRuleService.delete(id);
        return "ScoreRule supprimé avec succès.";
    }
    @GetMapping("/byChallenge/{challengeId}")
    public List<ScoreRule> getByChallenge(@PathVariable Long challengeId) {
        return scoreRuleService.getByChallenge(challengeId);
    }

}
