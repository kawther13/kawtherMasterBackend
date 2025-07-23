package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.*;
import com.pfe.challenge.Repository.*;
import com.pfe.challenge.Service.ChallengeStatistiqueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
@Service
public class ChallengeStatistiqueImpl implements ChallengeStatistiqueService {

    @Autowired
    private ChallengeRepository challengeRepository;

    @Autowired
    private SaleTransactionsRepository transactionRepository;

    @Autowired
    private ConditionRepository conditionRepository;

    @Autowired
    private ScoreRuleRepository scoreRuleRepository;

    @Autowired
    private ParticipantRepository participantRepository;

    @Autowired
    private ParticipationRepository participationRepository;
    @Override
    public Map<String, List<StatistiqueParticipant>> calculerStatistiques(String challengeName) {

        Challenge challenge = challengeRepository.findByName(challengeName)
                .orElseThrow(() -> new RuntimeException("Challenge non trouvé"));
        Long challengeId = challenge.getId();

        // 🔹 1. Récupérer les participations acceptées pour ce challenge
        List<Participation> participationsAcceptees = participationRepository
                .findByEtatAndChallenge("ACCEPTE", challenge);

// 🔹 2. Extraire la liste des codes des participants qui ont accepté
        Set<String> codesParticipantsAcceptes = participationsAcceptees.stream()
                .map(Participation::getCodePar)
                .collect(Collectors.toSet());

// 🔹 3. Récupérer les transactions comprises entre date début et fin du challenge ET liées aux participants acceptés
        List<SaleTransactions> transactions = transactionRepository.findAll().stream()
                .filter(t -> !t.getDateTransaction().isBefore(challenge.getDateDebut()))
                .filter(t -> !t.getDateTransaction().isAfter(challenge.getDateFin()))
                .filter(t -> codesParticipantsAcceptes.contains(t.getCodePar()))
                .toList();


        List<Condition> conditions = conditionRepository.findByChallengeId(challengeId);

        List<SaleTransactions> transactionsValides = transactions.stream()
                .filter(t -> conditions.stream().anyMatch(condition ->
                        (condition.getTypeContrat() == null || condition.getTypeContrat().equalsIgnoreCase(t.getTypeContrat())) &&
                                (condition.getPrime() <= t.getPrime()) &&
                                (condition.getProduits() == null || condition.getProduits().isEmpty() ||
                                        condition.getProduits().stream().anyMatch(p -> p.getName().equalsIgnoreCase(t.getProduit()))) &&
                                (condition.getPacks() == null || condition.getPacks().isEmpty() ||
                                        condition.getPacks().stream().anyMatch(p -> p.getName().equalsIgnoreCase(t.getPack())))
                ))
                .toList();

        Map<String, List<SaleTransactions>> transactionsParCodePar = transactionsValides.stream()
                .collect(Collectors.groupingBy(SaleTransactions::getCodePar));

        List<ScoreRule> scoreRules = scoreRuleRepository.findByChallengeId(challengeId);

        // Étape : Calcul de statistiques par participant
        List<StatistiqueParticipant> resultats = new ArrayList<>();

        for (Map.Entry<String, List<SaleTransactions>> entry : transactionsParCodePar.entrySet()) {
            String codePar = entry.getKey();
            List<SaleTransactions> transacts = entry.getValue();

            int nbContrats = transacts.size();
            double totalPrime = transacts.stream().mapToDouble(SaleTransactions::getPrime).sum();
            int totalScore = 0;

            for (SaleTransactions t : transacts) {
                for (ScoreRule rule : scoreRules) {
                    switch (rule.getTypeScore()) {
                        case "pack" -> {
                            if (rule.getPack() != null && rule.getPack().equalsIgnoreCase(t.getPack())) {
                                totalScore += rule.getPoint();
                            }
                        }
                        case "revenu" -> {
                            if (rule.getRevenu() != null && rule.getRevenu() > 0) {
                                int multiplicateur = (int) (t.getPrime() / rule.getRevenu());
                                if (multiplicateur > 0) {
                                    totalScore += multiplicateur * rule.getPoint();
                                }
                            }
                        }

                        case "typeContrat" -> {
                            if (rule.getTypeContrat() != null && rule.getTypeContrat().equalsIgnoreCase(t.getTypeContrat())) {
                                totalScore += rule.getPoint();
                            }
                        }
                    }
                }
            }

            resultats.add(new StatistiqueParticipant(codePar, nbContrats, totalPrime, totalScore, challengeId));
        }

        // Étape : Traitement par rôle
        List<Participant> participants = participantRepository.findAll();
        Map<String, Participant> mapParticipant = participants.stream()
                .collect(Collectors.toMap(Participant::getCodePar, p -> p));

        List<StatistiqueParticipant> agents = new ArrayList<>();
        List<StatistiqueParticipant> salaries = new ArrayList<>();
        List<StatistiqueParticipant> chefsAgence = new ArrayList<>();
        List<StatistiqueParticipant> chefsRegion = new ArrayList<>();

        // Séparer AGENT et SALARIE
        for (StatistiqueParticipant stat : resultats) {
            Participant p = mapParticipant.get(stat.getCodePar());
            if (p == null) continue;
            if ("AGENT".equalsIgnoreCase(p.getRole())) {
                agents.add(stat);
            } else if ("SALARIE".equalsIgnoreCase(p.getRole())) {
                salaries.add(stat);
            }
        }

        // Regrouper chefs d’agence par agence (salariés uniquement)
        Map<String, List<StatistiqueParticipant>> parAgence = salaries.stream()
                .collect(Collectors.groupingBy(stat -> mapParticipant.get(stat.getCodePar()).getAgence()));

        for (Map.Entry<String, List<StatistiqueParticipant>> entry : parAgence.entrySet()) {
            String agence = entry.getKey();
            List<StatistiqueParticipant> groupe = entry.getValue();

            int totalContrats = groupe.stream().mapToInt(StatistiqueParticipant::getNombreContrats).sum();
            double totalPrime = groupe.stream().mapToDouble(StatistiqueParticipant::getTotalPrime).sum();
            int totalScore = groupe.stream().mapToInt(StatistiqueParticipant::getScore).sum();

            Participant chefAgence = participants.stream()
                    .filter(p -> "CHEF_AGENCE".equals(p.getRole()) && agence.equals(p.getAgence()))
                    .findFirst()
                    .orElse(null);

            if (chefAgence != null) {
                chefsAgence.add(new StatistiqueParticipant(chefAgence.getCodePar(), totalContrats, totalPrime, totalScore, challengeId));
            }

        }

        // Regrouper chefs de région par région (agents + salariés)
        List<StatistiqueParticipant> tous = new ArrayList<>();
        tous.addAll(agents);
        tous.addAll(salaries);

        Map<String, List<StatistiqueParticipant>> parRegion = tous.stream()
                .collect(Collectors.groupingBy(stat -> mapParticipant.get(stat.getCodePar()).getRegion().getName()));


        for (Map.Entry<String, List<StatistiqueParticipant>> entry : parRegion.entrySet()) {
            String region = entry.getKey();
            List<StatistiqueParticipant> groupe = entry.getValue();

            int totalContrats = groupe.stream().mapToInt(StatistiqueParticipant::getNombreContrats).sum();
            double totalPrime = groupe.stream().mapToDouble(StatistiqueParticipant::getTotalPrime).sum();
            int totalScore = groupe.stream().mapToInt(StatistiqueParticipant::getScore).sum();

            // Trouver le participant chef de région correspondant à cette région
            Participant chefRegion = participants.stream()
                    .filter(p -> "CHEF_REGION".equals(p.getRole()) && region.equals(p.getRegion().getName()))
                    .findFirst()
                    .orElse(null);

            if (chefRegion != null) {
                chefsRegion.add(new StatistiqueParticipant(chefRegion.getCodePar(), totalContrats, totalPrime, totalScore, challengeId));
            }

        }

        // Retourner les 4 groupes dans une Map
        Map<String, List<StatistiqueParticipant>> mapResultats = new HashMap<>();
        mapResultats.put("AGENT", agents);
        mapResultats.put("SALARIE", salaries);
        mapResultats.put("CHEF_AGENCE", chefsAgence);
        mapResultats.put("CHEF_REGION", chefsRegion);

        return mapResultats;
    }
}

