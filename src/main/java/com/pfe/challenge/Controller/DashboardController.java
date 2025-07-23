package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:4200")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatsByChallenge(@RequestParam String challengeName) {
        Map<String, Object> stats = dashboardService.getStatsByChallengeName(challengeName);
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/revenu-chef-region")
    public ResponseEntity<Map<String, Double>> getRevenuChefRegion(@RequestParam String challengeName) {
        Map<String, Double> data = dashboardService.getRevenuParRegionChef(challengeName);
        return ResponseEntity.ok(data);
    }


    @GetMapping("/challenges")
    public ResponseEntity<List<Map<String, Object>>> getStatistiquesParChallenge(
            @RequestParam Long codePar) {
        List<Map<String, Object>> result = dashboardService.getStatistiquesParChallenge(codePar);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/challenge-encours")
    public ResponseEntity<List<Challenge>> getChallengesEnCours() {
        List<Challenge> challenges = dashboardService.getChallengeEnCours();
        if (challenges.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(challenges);
    }

    @GetMapping("/revenu-challenges-encours")
    public ResponseEntity<List<Map<String, Object>>> getRevenuParChallenge() {
        List<Map<String, Object>> stats = dashboardService.getRevenuTotalParChallengeEnCours();
        return ResponseEntity.ok(stats);
    }

}
