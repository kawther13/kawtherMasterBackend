package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.*;
import com.pfe.challenge.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ranking")
@CrossOrigin(origins = "http://localhost:4200")
public class RankingController {
    @Autowired
    private ChallengeRepository challengeRepository;
    @Autowired
    private ListeGainAgentRepository agentRepo;
    @Autowired
    private ListeGainCommercialRepository commercialRepo;
    @Autowired
    private ListeGainChefAgenceRepository chefAgenceRepo;
    @Autowired
    private ListeGainChefRegionRepository chefRegionRepo;

    @GetMapping("/{type}/{challengeName}")
    public List<?> getRankingByTypeAndChallenge(
            @PathVariable String type,
            @PathVariable String challengeName) {

        Challenge challenge = challengeRepository.findByName(challengeName)
                .orElseThrow(() -> new RuntimeException("Challenge not found"));

        Long challengeId = challenge.getId();

        switch (type.toLowerCase()) {
            case "agent":
                return agentRepo.findByChallengeId(challengeId);
            case "commercial":
                return commercialRepo.findByChallengeId(challengeId);
            case "chefagence":
                return chefAgenceRepo.findByChallengeId(challengeId);
            case "chefregion":
                return chefRegionRepo.findByChallengeId(challengeId);
            default:
                throw new RuntimeException("Unknown type: " + type);
        }
    }

}
