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
System.out.println(challengeId);
        // 🔹 1. Récupérer les participations acceptées pour ce challenge
        List<Participation> participationsAcceptees = participationRepository
                .findByEtatAndChallenge("ACCEPTE", challenge);
        /************************/

        for (Participation participation : participationsAcceptees) {
            System.out.println("ID: " + participation.getId());
            System.out.println("Participant: " + participation.getNom()); // si tu as un objet Participant
            System.out.println("État: " + participation.getEtat());
            System.out.println("Challenge: " + participation.getChallenge().getName());
            System.out.println("-------------------------");
        }

/**********************/
// 🔹 2. Extraire la liste des codes des participants qui ont accepté
        Set<String> codesParticipantsAcceptes = participationsAcceptees.stream()
                .map(Participation::getCodePar)
                .collect(Collectors.toSet());
        for (String code : codesParticipantsAcceptes) {
            System.out.println("Code participant accepté : " + code);
        }

// 🔹 3. Récupérer les transactions comprises entre date début et fin du challenge ET liées aux participants acceptés
        List<SaleTransactions> transactions = transactionRepository.findAll().stream()
                .filter(t -> !t.getDateTransaction().isBefore(challenge.getDateDebut()))
                .filter(t -> !t.getDateTransaction().isAfter(challenge.getDateFin()))
                .filter(t -> codesParticipantsAcceptes.contains(t.getCodePar()))
                .toList();
/***********************/

        for (SaleTransactions t : transactions) {
            System.out.println("ID Transaction : " + t.getId());
            System.out.println("Code Participant : " + t.getCodePar());
            System.out.println("Date : " + t.getDateTransaction());
            System.out.println("Montant : " + t.getTypeContrat()); // si ton entité a un montant
            System.out.println("-------------------------");
        }

/**********/

        List<Condition> conditions = conditionRepository.findByChallengeId(challengeId);
/****************/



        for (Condition c : conditions) {
            System.out.println("=== Condition ID: " + c.getId() + " ===");

            // Type de contrat
            System.out.println("Type de contrat: " +
                    (c.getTypeContrat() != null ? c.getTypeContrat().getLibelle() : "-"));

            // Prime
            System.out.println("Prime: " + c.getPrime());

            // Produits
            if (c.getProduits() != null && !c.getProduits().isEmpty()) {
                String produitsStr = c.getProduits().stream()
                        .map(Produit::getName)
                        .collect(Collectors.joining(", "));
                System.out.println("Produits: " + produitsStr);
            } else {
                System.out.println("Produits: -");
            }

            // Packs
            if (c.getPacks() != null && !c.getPacks().isEmpty()) {
                String packsStr = c.getPacks().stream()
                        .map(Pack::getName)
                        .collect(Collectors.joining(", "));
                System.out.println("Packs: " + packsStr);
            } else {
                System.out.println("Packs: -");
            }

            System.out.println("-------------------------");
        }


/***********************/
        List<SaleTransactions> transactionsValides = transactions.stream()
                .filter(t -> conditions.stream().anyMatch(condition ->
                        (condition.getTypeContrat() == null
                                || (condition.getTypeContrat().getLibelle() != null
                                && condition.getTypeContrat().getLibelle().equalsIgnoreCase(t.getTypeContrat())))
                                && (t.getPrime() >= condition.getPrime())
                                && (condition.getProduits() == null || condition.getProduits().isEmpty()
                                || condition.getProduits().stream()
                                .anyMatch(p -> p.getName() != null && p.getName().equalsIgnoreCase(t.getProduit())))
                                && (condition.getPacks() == null || condition.getPacks().isEmpty()
                                || condition.getPacks().stream()
                                .anyMatch(pk -> pk.getName() != null && pk.getName().equalsIgnoreCase(t.getPack())))
                ))
                .toList();

/***********************/
        transactionsValides.forEach(t -> {
            System.out.println("=== Transaction ID: " + t.getId() + " ===");
            System.out.println("Code Participant: " + t.getCodePar());
            System.out.println("Date Transaction: " + t.getDateTransaction());
            System.out.println("Type Contrat: " + t.getTypeContrat());
            System.out.println("Prime: " + t.getPrime());
            System.out.println("Produit: " + t.getProduit());
            System.out.println("Pack: " + t.getPack());
            System.out.println("-------------------------");
        });

/***********************/
        Map<String, List<SaleTransactions>> transactionsParCodePar = transactionsValides.stream()
                .collect(Collectors.groupingBy(SaleTransactions::getCodePar));
        /***/
        System.out.println("-----------SaleTran/--------------");
        for (Map.Entry<String, List<SaleTransactions>> entry : transactionsParCodePar.entrySet()) {
            String codePar = entry.getKey();
            List<SaleTransactions> transacts = entry.getValue();

            System.out.println("CodePar: " + codePar + " (total: " + transacts.size() + " transactions)");

            for (SaleTransactions t : transacts) {
                System.out.println(
                        "  → ID: " + t.getId() +
                                ", Produit: " + t.getProduit() +
                                ", Pack: " + t.getPack() +
                                ", TypeContrat: " + t.getTypeContrat() +
                                ", Prime: " + t.getPrime()
                );
            }
        }

        /***/
        System.out.println("-----------score--------------");
        List<ScoreRule> scoreRules = scoreRuleRepository.findByChallengeId(challengeId);
        for (ScoreRule sr : scoreRules) {
            System.out.println(
                    "ID: " + sr.getId() +
                            ", TypeScore: " + (sr.getTypeScore() != null ? sr.getTypeScore().getLibelle() : "—") +
                            ", Point: " + sr.getPoint() +
                            ", Revenu: " + sr.getRevenu() +
                            ", Pack: " + (sr.getPack() != null ? sr.getPack().getName() : "—") +
                            ", TypeContrat: " + (sr.getTypeContrat() != null ? sr.getTypeContrat().getLibelle() : "—")
            );
        }

        // Étape : Calcul de statistiques par participant
        List<StatistiqueParticipant> resultats = new ArrayList<>();
/*****/
        System.out.println("-----------Calcul de statistiques par participant--------------");
        for (StatistiqueParticipant sp : resultats) {
            System.out.println(sp);
        }

/***/
        for (Map.Entry<String, List<SaleTransactions>> entry : transactionsParCodePar.entrySet()) {
            String codePar = entry.getKey();
            List<SaleTransactions> transacts = entry.getValue();

            /*****/

            for (SaleTransactions t : transacts) {
                System.out.println(
                        "Transaction ID: " + t.getId() +
                                ", TypeContrat: " + t.getTypeContrat() +
                                ", Produit: " + t.getProduit() +
                                ", Pack: " + t.getPack() +
                                ", Prime: " + t.getPrime()
                );
            }
            /***/
            int nbContrats = transacts.size();
            double totalPrime = transacts.stream().mapToDouble(SaleTransactions::getPrime).sum();
            int totalScore = 0;

            for (SaleTransactions t : transacts) {
                for (ScoreRule rule : scoreRules) {
                    String libelle = rule.getTypeScore() != null ? rule.getTypeScore().getLibelle() : null;

                    if (libelle == null) {
                        throw new IllegalArgumentException("Type de score invalide ou libelle manquant");
                    }

                    switch (libelle.toLowerCase()) {
                        case "pack" -> {
                            if (rule.getPack() != null && rule.getPack().getName().equalsIgnoreCase(t.getPack())) {
                                System.out.println("[PACK] Rule Pack: " + rule.getPack().getName() + " === Transaction Pack: " + t.getPack());
                                totalScore += rule.getPoint();
                                System.out.println(totalScore);
                            }
                        }

                        case "revenu" -> {
                            if (rule.getRevenu() != null && rule.getRevenu() > 0) {
                                System.out.println("[REVENU] Seuil revenu: " + rule.getRevenu() + " === Prime transaction: " + t.getPrime());

                                int multiplicateur = (int) (t.getPrime() / rule.getRevenu());
                                if (multiplicateur > 0) {
                                    totalScore += multiplicateur * rule.getPoint();
                                    System.out.println(totalScore);
                                    System.out.println("[REVENU] Multiplicateur: " + multiplicateur + " → + " + (multiplicateur * rule.getPoint()) + " points");
                                }
                            }
                        }

                        case "typecontrat" -> {
                            if (rule.getTypeContrat() != null && t.getTypeContrat() != null &&
                                    rule.getTypeContrat().getLibelle().equalsIgnoreCase(t.getTypeContrat())) {

                                System.out.println("[TYPE CONTRAT] Rule Type: " + rule.getTypeContrat().getLibelle() + " === Transaction Type: " + t.getTypeContrat());
                                totalScore += rule.getPoint();
                                System.out.println(totalScore);
                            } else {
                                System.out.println("[TYPE CONTRAT] ❌ Pas de correspondance ou données nulles.");
                            }
                        }

                        default -> System.out.println("❗ Type de score inconnu : " + libelle);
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

