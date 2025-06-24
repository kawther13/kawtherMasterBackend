package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.ConditionGain;
import com.pfe.challenge.Repository.ChallengeRepository;
import com.pfe.challenge.Repository.ConditionGainRepository;
import com.pfe.challenge.Service.ConditionGainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConditionGainServiceImpl implements ConditionGainService {

    @Autowired
    private ConditionGainRepository conditionGainRepository;

    @Autowired
    private ChallengeRepository challengeRepository;

    @Override
    public ConditionGain addConditionGain(Long challengeId, ConditionGain conditionGain) {
        Challenge challenge = challengeRepository.findById(challengeId)
                .orElseThrow(() -> new RuntimeException("Challenge not found"));

        conditionGain.setChallenge(challenge);
        return conditionGainRepository.save(conditionGain);
    }

    @Override
    public ConditionGain updateConditionGain(Long id, ConditionGain conditionGain) {
        ConditionGain existing = conditionGainRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ConditionGain not found"));

        existing.setRole(conditionGain.getRole());
        existing.setTypeContrat(conditionGain.getTypeContrat());
        existing.setNbrContrat(conditionGain.getNbrContrat());
        existing.setPrime(conditionGain.getPrime());

        return conditionGainRepository.save(existing);
    }

    @Override
    public void deleteConditionGain(Long id) {
        conditionGainRepository.deleteById(id);
    }

    @Override
    public List<ConditionGain> getConditionGainsByChallenge(Long challengeId) {
        return conditionGainRepository.findByChallengeId(challengeId);
    }
}
