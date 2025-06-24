package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Condition;
import com.pfe.challenge.Model.ConditionProduitPack;
import com.pfe.challenge.Model.Pack;
import com.pfe.challenge.Model.Produit;
import com.pfe.challenge.Repository.ConditionRepository;
import com.pfe.challenge.Repository.PackRepository;
import com.pfe.challenge.Repository.ProduitRepository;
import com.pfe.challenge.Service.ConditionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConditionServiceImpl implements ConditionService {

    @Autowired
    private ConditionRepository conditionRepository;

    @Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private PackRepository packRepository;
    @Override
    public Condition saveCondition(Condition conditionPayload) {
       return  conditionPayload;
    }
    @Override
    public List<Condition> getAllConditions() {
        return conditionRepository.findAll();
    }


    @Override
    public List<Condition> getConditionsByChallenge(Long challengeId) {
        return conditionRepository.findByChallengeId(challengeId);
    }

    @Override
    public void deleteCondition(Long conditionId) {
        if (!conditionRepository.existsById(conditionId)) {
            throw new RuntimeException("Condition not found");
        }
        conditionRepository.deleteById(conditionId);
    }

    @Override
    public Condition updateCondition(Long conditionId, Condition conditionDetails) {

        Condition condition = conditionRepository.findById(conditionId)
                .orElseThrow(() -> new RuntimeException("Condition not found"));

        condition.setTypeContrat(conditionDetails.getTypeContrat());
        condition.setPrime(conditionDetails.getPrime());

        List<Produit> produits = conditionDetails.getProduits().stream()
                .map(p -> produitRepository.findById(p.getId())
                        .orElseThrow(() -> new RuntimeException("Produit not found")))
                .collect(Collectors.toList());
        condition.setProduits(produits);

        List<Pack> packs = conditionDetails.getPacks().stream()
                .map(p -> packRepository.findById(p.getId())
                        .orElseThrow(() -> new RuntimeException("Pack not found")))
                .collect(Collectors.toList());
        condition.setPacks(packs);

        return conditionRepository.save(condition);
    }
}


