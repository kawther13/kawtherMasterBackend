package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Repository.ChallengeRepository;
import com.pfe.challenge.Service.ChallengeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ChallengeServiceImpl  implements ChallengeService {
    @Autowired
    private ChallengeRepository challengeRepository;

    @Override
    public Challenge saveChallenge(Challenge challenge) {
        return challengeRepository.save(challenge);
    }

    @Override
    public List<Challenge> getAllChallenges() {
        return challengeRepository.findAll();
    }

    @Override
    public Optional<Challenge> getChallengeById(Long id) {
        return challengeRepository.findById(id);
    }

    @Override
    public Challenge updateChallenge(Long id, Challenge challenge) {
        Optional<Challenge> existing = challengeRepository.findById(id);
        if (existing.isPresent()) {
            Challenge toUpdate = existing.get();
            toUpdate.setName(challenge.getName());
            toUpdate.setDateDebut(challenge.getDateDebut());
            toUpdate.setDateFin(challenge.getDateFin());
            toUpdate.setDescription(challenge.getDescription());

            return challengeRepository.save(toUpdate);
        } else {
            throw new RuntimeException("Challenge not found with id " + id);
        }
    }

    @Override
    public void deleteChallenge(Long id) {
        challengeRepository.deleteById(id);
    }
}


