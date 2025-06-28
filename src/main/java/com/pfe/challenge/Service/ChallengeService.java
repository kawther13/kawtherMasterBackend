package com.pfe.challenge.Service;


import com.pfe.challenge.Model.Challenge;

import java.util.List;


import java.util.Optional;
import java.util.stream.Collectors;


public interface ChallengeService {
    Challenge saveChallenge(Challenge challenge);

    List<Challenge> getAllChallenges();

    Optional<Challenge> getChallengeById(Long id);

    Challenge updateChallenge(Long id, Challenge challenge);

    void deleteChallenge(Long id);
}