package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Classement;
import com.pfe.challenge.Model.ConditionGain;
import com.pfe.challenge.Model.Participation;
import com.pfe.challenge.Repository.ClassementRepository;
import com.pfe.challenge.Repository.ConditionGainRepository;
import com.pfe.challenge.Repository.ParticipationRepository;
import com.pfe.challenge.Service.DashboardChallengeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard-challenge")
public class DashboardChallengeController {

    @Autowired
    private DashboardChallengeService dashboardChallengeService;
    @Autowired
    private ClassementRepository classementRepository ;
    @Autowired
    private  ParticipationRepository participationRepository ;
    @Autowired
    private ConditionGainRepository conditionGainRepository ;
    /**
     * Retourne tous les KPI Participation pour un challenge
     */
    @GetMapping("/{challengeId}/participation-stats")
    public ResponseEntity<Map<String, Object>> getParticipationStats(@PathVariable Long challengeId) {
        Map<String, Object> stats = dashboardChallengeService.getParticipationStats(challengeId);
        return ResponseEntity.ok(stats);
    }


    @GetMapping("/{challengeId}/participants")
    public ResponseEntity<List<Map<String, Object>>> getParticipantsWithStatus(@PathVariable Long challengeId) {
        // Récupérer les participants acceptés
        List<Participation> participants = participationRepository.findByChallengeIdAndEtat(challengeId, "ACCEPTE");

        // Charger les classements pour ce challenge
        List<Classement> classements = classementRepository.findByChallengeId(challengeId);

        // Préparer une Map codePar → Classement pour un accès rapide
        Map<String, Classement> classementMap = new HashMap<>();
        if (classements != null) {
            for (Classement c : classements) {
                classementMap.put(c.getCodePar(), c);
            }
        }

        // Transformer en DTO avec état calculé
        List<Map<String, Object>> result = participants.stream()
                .map(p -> {
                    Map<String, Object> dto = new HashMap<>();
                    dto.put("codePar", p.getCodePar());
                    dto.put("nom", p.getNom());
                    dto.put("role", p.getRole());

                    Classement classement = classementMap.get(p.getCodePar());

                    String etat = (classement != null && classement.getNombreContrats() > 0)
                            ? "ACTIVE"
                            : "INACTIVE";

                    dto.put("etat", etat);

                    return dto;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }
    @GetMapping("/{challengeId}")
    public Map<String, Object> getStats(@PathVariable Long challengeId) {
        System.out.println("id controllor"+challengeId);
        return dashboardChallengeService.getRevenuEtContrats(challengeId);
    }

    @GetMapping("/{id}/revenu-par-produit")
    public Map<String, Double> getRevenueByProduit(@PathVariable Long id) {
        return dashboardChallengeService.getRevenueByProduitForChallenge(id);
    }


    @GetMapping
    public ResponseEntity<List<Classement>> getTopClassement(
            @RequestParam Long challengeId,
            @RequestParam String role,
            @RequestParam int n) {
        List<Classement> topList = dashboardChallengeService.getTopNByChallengeAndRole(challengeId, role, n);
        return ResponseEntity.ok(topList);
    }
    @GetMapping("/classement/{codePar}/{challengeId}")
    public List<Classement> getClassementByCodeParEtChallenge(
            @PathVariable String codePar,
            @PathVariable Long challengeId) {

        System.out.println("CodePar: " + codePar + ", ChallengeId: " + challengeId);

        return classementRepository.findByChallengeIdAndCodePar(challengeId, codePar);
    }

    @GetMapping("/condition-gain/{challengeId}/{role}")
    public ResponseEntity<ConditionGain> getConditionGain(
            @PathVariable Long challengeId,
            @PathVariable String role) {
        return ResponseEntity.of(conditionGainRepository.findByChallengeIdAndRole(challengeId, role));
    }

    /***********************************/

}

