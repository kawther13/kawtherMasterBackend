package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.*;
import com.pfe.challenge.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class GainAttributionService {

    @Autowired private ChallengeRepository challengeRepo;
    @Autowired private ConditionRepository conditionRepo;
    @Autowired private ScoreRuleRepository scoreRuleRepo;
    @Autowired private RolePalierRepository rolePalierRepo;

    @Autowired private ListeGainAgentRepository agentRepo;
    @Autowired private ListeGainCommercialRepository commercialRepo;
    @Autowired private ListeGainChefAgenceRepository chefAgenceRepo;
    @Autowired private ListeGainChefRegionRepository chefRegionRepo;

    @Autowired private GainAgentRepository gainAgentRepo;
    @Autowired private GainCommercialRepository gainCommercialRepo;
    @Autowired private GainChefAgenceRepository gainChefAgenceRepo;
    @Autowired private GainChefRegionRepository gainChefRegionRepo;

    @Autowired private PalierClassementRepository palierClassementRepo;
    @Autowired private PalierIntervalleRepository palierIntervalleRepo;
    @Autowired private PalierCommissionRepository palierCommissionRepo;

    public void executerGainPourChallenge(Long challengeId) {

        Challenge challenge = challengeRepo.findById(challengeId)
                .orElseThrow(() -> new RuntimeException("Challenge non trouvé"));

        List<Condition> conditions = conditionRepo.findByChallengeId(challengeId);
        List<ScoreRule> scoreRules = scoreRuleRepo.findByChallengeId(challengeId);
        List<RolePalier> rolePaliers = rolePalierRepo.findByChallengeId(challengeId);

        List<ListeGainAgent> agentGains = agentRepo.findByChallengeId(challengeId);
        List<ListeGainCommercial> commercialGains = commercialRepo.findByChallengeId(challengeId);

        for (RolePalier rolePalier : rolePaliers) {

            String role = rolePalier.getRole();
            String typeGain = rolePalier.getTypeGain();

            Map<Object, Integer> scores = new HashMap<>();
            Map<Object, Double> primes = new HashMap<>();

            // === Préparation des scores & primes ===
            if ("AGENT".equalsIgnoreCase(role)) {
                for (ListeGainAgent gain : agentGains) {
                    if (!matchesCondition(gain.getTypeContrat(), gain.getPrime(), gain.getPacks(), gain.getProduits(), conditions)) continue;
                    int score = calculerScore(gain.getPacks(), gain.getTypeContrat(), gain.getPrime(), scoreRules);
                    scores.put(gain, score);
                    primes.put(gain, gain.getPrime());
                }
            }
            else if ("COMMERCANT".equalsIgnoreCase(role)) {
                for (ListeGainCommercial gain : commercialGains) {
                    if (!matchesCondition(gain.getTypeContrat(), gain.getPrime(), gain.getPacks(), gain.getProduits(), conditions)) continue;
                    int score = calculerScore(gain.getPacks(), gain.getTypeContrat(), gain.getPrime(), scoreRules);
                    scores.put(gain, score);
                    primes.put(gain, gain.getPrime());
                }
            }
           /* else if ("CHEF_AGENCE".equalsIgnoreCase(role)) {
                Map<String, List<ListeGainCommercial>> byAgence = commercialGains.stream()
                        .filter(g -> matchesCondition(g.getTypeContrat(), g.getPrime(), g.getPacks(), g.getProduits(), conditions))
                        .collect(Collectors.groupingBy(ListeGainCommercial::getNameAgence));

                for (Map.Entry<String, List<ListeGainCommercial>> entry : byAgence.entrySet()) {
                    int total = 0; double prime = 0;
                    for (ListeGainCommercial g : entry.getValue()) {
                        total += calculerScore(g.getPacks(), g.getTypeContrat(), g.getPrime(), scoreRules);
                        prime += g.getPrime();
                    }
                    scores.put(entry.getKey(), total);
                    primes.put(entry.getKey(), prime);
                }

            }*/
            else if ("CHEF_REGION".equalsIgnoreCase(role)) {
                Map<String, List<Object[]>> byRegion = new HashMap<>();
                agentGains.stream()
                        .filter(a -> matchesCondition(a.getTypeContrat(), a.getPrime(), a.getPacks(), a.getProduits(), conditions))
                        .forEach(a -> byRegion
                                .computeIfAbsent(a.getNomRegion(), k -> new ArrayList<>())
                                .add(new Object[]{a.getPacks(), a.getTypeContrat(), a.getPrime()}));

                commercialGains.stream()
                        .filter(c -> matchesCondition(c.getTypeContrat(), c.getPrime(), c.getPacks(), c.getProduits(), conditions))
                        .forEach(c -> byRegion
                                .computeIfAbsent(c.getNomRegion(), k -> new ArrayList<>())
                                .add(new Object[]{c.getPacks(), c.getTypeContrat(), c.getPrime()}));

                for (Map.Entry<String, List<Object[]>> entry : byRegion.entrySet()) {
                    int totalScore = 0; double totalPrime = 0;
                    for (Object[] tuple : entry.getValue()) {
                        String packs = (String) tuple[0];
                        String typeContrat = (String) tuple[1];
                        Double prime = (Double) tuple[2];
                        totalScore += calculerScore(packs, typeContrat, prime, scoreRules);
                        totalPrime += prime;
                    }
                    scores.put(entry.getKey(), totalScore);
                    primes.put(entry.getKey(), totalPrime);
                }
            }

            // === Classement des scores ===
            List<Map.Entry<Object, Integer>> sorted = scores.entrySet().stream()
                    .sorted(Map.Entry.<Object, Integer>comparingByValue().reversed())
                    .toList();

            int rang = 1, index = 0;

            // === Attribution gain selon type ===
            switch (typeGain.toLowerCase()) {
                case "classement":
                    List<PalierClassement> classements = palierClassementRepo.findByRolePalierId(rolePalier.getId());
                    for (PalierClassement palier : classements) {
                        for (int i = 0; i < palier.getNbr() && index < sorted.size(); i++) {
                            var entry = sorted.get(index++);
                            saveFinalGain(entry.getKey(), role, entry.getValue(), rang++, palier.getMontant(), challenge);
                        }
                    }
                    break;

                case "intervalle":
                    List<PalierIntervalle> intervalles = palierIntervalleRepo.findByRolePalierId(rolePalier.getId());
                    for (var entry : sorted) {
                        double montant = 0;
                        for (PalierIntervalle p : intervalles) {
                            if (entry.getValue() >= p.getMin() && entry.getValue() <= p.getMax()) {
                                montant = p.getMontant();
                                break;
                            }
                        }
                        saveFinalGain(entry.getKey(), role, entry.getValue(), rang++, montant, challenge);
                    }
                    break;

                case "commission":
                    List<PalierCommission> commissions = palierCommissionRepo.findByRolePalierId(rolePalier.getId());
                    for (var entry : sorted) {
                        Object key = entry.getKey();
                        double prime = primes.get(key);
                        double montant = 0;
                        for (PalierCommission p : commissions) {
                            if (prime >= p.getMin() && prime <= p.getMax()) {
                                montant = prime * p.getPourcentage() / 100.0;
                                break;
                            }
                        }
                        saveFinalGain(key, role, entry.getValue(), rang++, montant, challenge);
                    }
                    break;

                default:
                    throw new RuntimeException("Type de gain inconnu : " + typeGain);
            }
        }

        System.out.println("✅ Attribution terminée pour Challenge ID = " + challengeId);
    }


    private void saveFinalGain(Object source, String role, int score, int rang, double montant, Challenge challenge) {
        if ("AGENT".equalsIgnoreCase(role)) {
            ListeGainAgent g = (ListeGainAgent) source;
            GainAgent res = new GainAgent(null, g.getNameSale(), g.getNomRegion(), rang, score, montant, challenge);
            gainAgentRepo.save(res);
        } else if ("COMMERCANT".equalsIgnoreCase(role)) {
            ListeGainCommercial g = (ListeGainCommercial) source;
            GainCommercial res = new GainCommercial(null, g.getNameSale(), g.getNomRegion(), rang, score, montant, challenge);
            gainCommercialRepo.save(res);
        } else if ("CHEF_AGENCE".equalsIgnoreCase(role)) {
            String nomAgence = (String) source;
            GainChefAgence res = new GainChefAgence(null, nomAgence, rang, score, montant, challenge);
            gainChefAgenceRepo.save(res);
        } else if ("CHEF_REGION".equalsIgnoreCase(role)) {
            String nomRegion = (String) source;
            GainChefRegion res = new GainChefRegion(null, nomRegion, rang, score, montant, challenge);
            gainChefRegionRepo.save(res);
        }
    }

    private boolean matchesCondition(String typeContrat, double prime, String packs, String produits, List<Condition> conditions) {
        for (Condition cond : conditions) {
            // Vérifie si AU MOINS un produit du condition est dans la chaîne produits
            boolean produitOk = false;
            if (produits != null && !produits.isEmpty()) {
                for (Produit p : cond.getProduits()) {
                    if (produits.contains(p.getName())) {
                        produitOk = true;
                        break;
                    }
                }
            }

            // Vérifie si AU MOINS un pack du condition est dans la chaîne packs
            boolean packOk = false;
            if (packs != null && !packs.isEmpty()) {
                for (Pack p : cond.getPacks()) {
                    if (packs.contains(p.getName())) {
                        packOk = true;
                        break;
                    }
                }
            }

            // Vérifie le typeContrat et la prime
            boolean contratOk = cond.getTypeContrat() == null ||
                    (typeContrat != null && typeContrat.equalsIgnoreCase(cond.getTypeContrat()));

            if (contratOk && prime >= cond.getPrime() && (produitOk || packOk)) {
                return true;
            }
        }
        return false;
    }


    private int calculerScore(String packs, String typeContrat, Double prime, List<ScoreRule> rules) {
        int score = 0;
        for (ScoreRule sr : rules) {
            if ("pack".equalsIgnoreCase(sr.getTypeScore()) && packs != null && packs.contains(sr.getPack())) score += sr.getPoint();
            if ("typeContrat".equalsIgnoreCase(sr.getTypeScore()) && typeContrat != null && typeContrat.equalsIgnoreCase(sr.getTypeContrat())) score += sr.getPoint();
            if ("revenu".equalsIgnoreCase(sr.getTypeScore()) && prime >= sr.getRevenu()) score += sr.getPoint();
        }
        return score;
    }
}