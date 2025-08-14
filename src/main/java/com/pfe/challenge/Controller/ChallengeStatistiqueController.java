package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.StatistiqueParticipant;
import com.pfe.challenge.Service.ChallengeStatistiqueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/statistiques")
public class ChallengeStatistiqueController {

    @Autowired
    private ChallengeStatistiqueService challengeStatistiqueService;

    @GetMapping("/{challengeName}")
    public ResponseEntity<Map<String, List<StatistiqueParticipant>>> getStatistiques(@PathVariable String challengeName) {

        Map<String, List<StatistiqueParticipant>> statistiques = challengeStatistiqueService.calculerStatistiques(challengeName);
        return ResponseEntity.ok(statistiques);
    }
}
