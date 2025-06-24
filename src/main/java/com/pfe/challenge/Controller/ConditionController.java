package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.Condition;
import com.pfe.challenge.Model.Pack;
import com.pfe.challenge.Model.Produit;
import com.pfe.challenge.Repository.ChallengeRepository;
import com.pfe.challenge.Repository.ConditionRepository;
import com.pfe.challenge.Repository.PackRepository;
import com.pfe.challenge.Repository.ProduitRepository;
import com.pfe.challenge.Service.ConditionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/conditions")

@CrossOrigin(origins = "http://localhost:4200")
public class ConditionController {

    @Autowired
    private ConditionService conditionService;
    @Autowired
    private ProduitRepository produitRepository;
    @Autowired
    private PackRepository packRepository;
    @Autowired
    private ChallengeRepository challengeRepository;
    @Autowired
    private ConditionRepository conditionRepository;
    @PostMapping ("/conditions")
    public Condition saveCondition(@RequestBody Condition condition) {
        return conditionService.saveCondition(condition);
    }

    @GetMapping
    public List<Condition> getAllConditions() {
        return conditionService.getAllConditions();
    }


    @PostMapping("/{challengeId}")
    public ResponseEntity<?> createCondition(
            @PathVariable Long challengeId,
            @RequestBody Condition condition) {


            Challenge challenge = challengeRepository.findById(challengeId)
                    .orElseThrow(() -> new RuntimeException("Challenge not found"));

            condition.setChallenge(challenge);

            List<Produit> produits = condition.getProduits().stream()
                    .map(p -> produitRepository.findById(p.getId())
                            .orElseThrow(() -> new RuntimeException("Produit not found")))
                    .collect(Collectors.toList());
            condition.setProduits(produits);

            List<Pack> packs = condition.getPacks().stream()
                    .map(p -> packRepository.findById(p.getId())
                            .orElseThrow(() -> new RuntimeException("Pack not found")))
                    .collect(Collectors.toList());
            condition.setPacks(packs);

            Condition saved = conditionRepository.save(condition);
            return ResponseEntity.ok(saved);


    }

    @GetMapping("/byChallenge/{challengeId}")
    public ResponseEntity<List<Condition>> getConditionsByChallenge(@PathVariable Long challengeId) {
        List<Condition> conditions = conditionService.getConditionsByChallenge(challengeId);
        return ResponseEntity.ok(conditions);
    }

    @DeleteMapping("/{conditionId}")
    public ResponseEntity<Void> deleteCondition(@PathVariable Long conditionId) {
        conditionService.deleteCondition(conditionId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{conditionId}")
    public ResponseEntity<Condition> updateCondition(
            @PathVariable Long conditionId,
            @RequestBody Condition conditionDetails) {

        Condition updated = conditionService.updateCondition(conditionId, conditionDetails);
        return ResponseEntity.ok(updated);
    }
}



