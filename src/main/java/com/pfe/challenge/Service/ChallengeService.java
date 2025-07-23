package com.pfe.challenge.Service;


import com.pfe.challenge.Model.Challenge;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


import java.util.Optional;
import java.util.stream.Collectors;


public interface ChallengeService {
    Challenge saveChallenge(Challenge challenge);

    public Page<Challenge> getAllChallenges(Pageable pageable);

    Optional<Challenge> getChallengeById(Long id);

    Challenge updateChallenge(Long id, Challenge challenge);

    void deleteChallenge(Long id);
}