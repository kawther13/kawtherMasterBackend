package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.*;
import com.pfe.challenge.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TransactionVerificationService {

    @Autowired
    private SaleTransactionRepository transactionRepo;

    @Autowired
    private ConditionGainRepository conditionRepo;

    @Autowired
    private ListeGainAgentRepository agentRepo;

    @Autowired
    private ListeGainCommercialRepository commercialRepo;

    @Autowired
    private ListeGainChefAgenceRepository chefAgenceRepo;

    @Autowired
    private ListeGainChefRegionRepository chefRegionRepo;
    @Autowired
    private ChallengeRepository challengeRepo ;

    public void verifyTransactionsForChallenge(Long challengeId) {
        agentRepo.deleteAll();
        commercialRepo.deleteAll();
        chefAgenceRepo.deleteAll();
        chefRegionRepo.deleteAll();

        // ✅ 1) Récupère le Challenge
        Challenge challenge = challengeRepo.findById(challengeId)
                .orElseThrow(() -> new RuntimeException("Challenge not found with ID: " + challengeId));

        // ✅ 2) Récupère les transactions liées
        List<SaleTransaction> transactions = transactionRepo.findByChallengeId(challengeId);

        // ✅ 3) Récupère les conditions liées
        List<ConditionGain> conditions = conditionRepo.findByChallengeId(challengeId);

        // === 1️⃣ AGENT & COMMERCANT ===
        for (SaleTransaction t : transactions) {
            for (ConditionGain c : conditions) {

                // AGENT
                if ("AGENT".equalsIgnoreCase(c.getRole()) && "AGENT".equalsIgnoreCase(t.getTypeAgence())) {
                    if (t.getNbrContrat() >= c.getNbrContrat()
                            && t.getPrime() >= c.getPrime()
                            && t.getTypeContrat().equalsIgnoreCase(c.getTypeContrat().getLibelle())) {

                        ListeGainAgent gain = new ListeGainAgent(
                                null,
                                t.getNbrContrat(),
                                t.getTypeContrat(),
                                t.getPrime(),
                               null,
                               null,
                                t.getNomRegion(),
                                t.getNameSale(),
                                t.getTypeAgence(),
                                "AGENT",
                                challenge
                        );
                        agentRepo.save(gain);
                    }
                }

                // COMMERCANT
                if ("COMMERCANT".equalsIgnoreCase(c.getRole()) && "COMMERCANT".equalsIgnoreCase(t.getTypeAgence())) {
                    if (t.getNbrContrat() >= c.getNbrContrat()
                            && t.getPrime() >= c.getPrime()
                            && t.getTypeContrat().equalsIgnoreCase(c.getTypeContrat().getLibelle())) {

                        ListeGainCommercial gain = new ListeGainCommercial(
                                null,
                                t.getNbrContrat(),
                                t.getTypeContrat(),
                                t.getPrime(),
                                null,       // ✅ passe la liste directement
                                null,
                                t.getNomRegion(),
                                t.getNameSale(),
                                t.getTypeAgence(),
                                "COMMERCANT",
                                challenge
                        );
                        commercialRepo.save(gain);
                    }
                }
            }
        }

        // === 2️⃣ CHEF AGENCE ===
        Map<String, List<SaleTransaction>> byAgence = transactions.stream()
                .filter(t -> "COMMERCANT".equalsIgnoreCase(t.getTypeAgence()))
                .filter(t -> t.getNameAgence() != null)
                .collect(Collectors.groupingBy(SaleTransaction::getNameAgence));

        System.out.println("=== CHEF AGENCE ===");
        System.out.println("Nombre d'agences trouvées : " + byAgence.size());

        for (Map.Entry<String, List<SaleTransaction>> entry : byAgence.entrySet()) {
            String nameAgence = entry.getKey();
            List<SaleTransaction> list = entry.getValue();

            int totalNbr = list.stream().mapToInt(SaleTransaction::getNbrContrat).sum();
            double totalPrime = list.stream().mapToDouble(SaleTransaction::getPrime).sum();

            // Packs et Produits agrégés
            List<String> packsList = list.stream()
                    .flatMap(t -> t.getPacks().stream())
                    .distinct()
                    .collect(Collectors.toList());

            List<String> produitsList = list.stream()
                    .flatMap(t -> t.getProduits().stream())
                    .distinct()
                    .collect(Collectors.toList());

            System.out.println("------");
            System.out.println("Agence : " + nameAgence);
            System.out.println("Total Contrats : " + totalNbr);
            System.out.println("Total Prime : " + totalPrime);

            for (ConditionGain c : conditions) {
                if ("CHEF_AGENCE".equalsIgnoreCase(c.getRole())) {
                    System.out.println("Condition attendue => Contrats : " + c.getNbrContrat() + ", Prime : " + c.getPrime());

                    if (totalNbr >= c.getNbrContrat() && totalPrime >= c.getPrime()) {
                        System.out.println("✅ Condition validée pour agence : " + nameAgence);

                        ListeGainChefAgence gain = new ListeGainChefAgence(
                                null,
                                totalNbr,
                                null,
                                totalPrime,
                                null,      // ✅ passe la liste
                               null,   // ✅ passe la liste
                                nameAgence,
                                null,
                                "COMMERCANT",
                                "CHEF_AGENCE",
                                challenge
                        );
                        chefAgenceRepo.save(gain);
                        break; // ✅ Une seule fois si OK
                    } else {
                        System.out.println("❌ Condition NON validée pour agence : " + nameAgence);
                    }
                }
            }
        }

        // === 3️⃣ CHEF REGION ===
        Map<String, List<SaleTransaction>> byRegion = transactions.stream()
                .filter(t -> "AGENT".equalsIgnoreCase(t.getTypeAgence())
                        || "COMMERCANT".equalsIgnoreCase(t.getTypeAgence()))
                .filter(t -> t.getNomRegion() != null)
                .collect(Collectors.groupingBy(SaleTransaction::getNomRegion));

        System.out.println("=== CHEF REGION ===");
        System.out.println("Nombre de régions trouvées : " + byRegion.size());

        for (Map.Entry<String, List<SaleTransaction>> entry : byRegion.entrySet()) {
            String region = entry.getKey();
            List<SaleTransaction> list = entry.getValue();

            int totalNbr = list.stream().mapToInt(SaleTransaction::getNbrContrat).sum();
            double totalPrime = list.stream().mapToDouble(SaleTransaction::getPrime).sum();

            List<String> packsList = list.stream()
                    .flatMap(t -> t.getPacks().stream())
                    .distinct()
                    .collect(Collectors.toList());

            List<String> produitsList = list.stream()
                    .flatMap(t -> t.getProduits().stream())
                    .distinct()
                    .collect(Collectors.toList());

            System.out.println("------");
            System.out.println("Region : " + region);
            System.out.println("Total Contrats : " + totalNbr);
            System.out.println("Total Prime : " + totalPrime);

            for (ConditionGain c : conditions) {
                if ("CHEF_REGION".equalsIgnoreCase(c.getRole())) {
                    System.out.println("Condition attendue => Contrats : " + c.getNbrContrat() + ", Prime : " + c.getPrime());

                    if (totalNbr >= c.getNbrContrat() && totalPrime >= c.getPrime()) {
                        System.out.println("✅ Condition validée pour région : " + region);

                        ListeGainChefRegion gain = new ListeGainChefRegion(
                                null,
                                totalNbr,
                                null,
                                totalPrime,
                                null,      // ✅ passe liste
                               null,   // ✅ passe liste
                                region,
                                null,
                                challenge
                        );
                        chefRegionRepo.save(gain);
                        break; // ✅ Une seule fois si OK
                    } else {
                        System.out.println("❌ Condition NON validée pour région : " + region);
                    }
                }
            }
        }
    }

}