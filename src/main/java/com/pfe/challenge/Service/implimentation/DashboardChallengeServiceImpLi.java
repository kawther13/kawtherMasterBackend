package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.*;
import com.pfe.challenge.Repository.*;
import com.pfe.challenge.Service.DashboardChallengeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class DashboardChallengeServiceImpLi  implements DashboardChallengeService {

    @Autowired
    private ParticipationRepository participationRepository;

    @Autowired
    private ClassementRepository classementRepository;
    @Autowired
    private ChallengeRepository challengeRepository ;
    @Autowired
    private ConditionRepository conditionRepository ;
    @Autowired
    private SaleTransactionsRepository transactionRepository;
    /**
     * KPI Participation
     */
    @Override
    public Map<String, Object> getParticipationStats(Long challengeId) {
        Map<String, Object> stats = new HashMap<>();

        // Nombre total de participants acceptés
        long totalAccepted = participationRepository.countByChallenge_IdAndEtat(challengeId, "ACCEPTE");

        // Calcul actifs / inactifs
        List<Participation> acceptedParticipants =
                participationRepository.findByChallenge_IdAndEtat(challengeId, "ACCEPTE");

        long activeCount = 0;
        long inactiveCount = 0;

        for (Participation p : acceptedParticipants) {
            boolean isActive = classementRepository
                    .existsByChallengeIdAndCodeParAndNombreContratsGreaterThan(challengeId, p.getCodePar(), 0);
            if (isActive) {
                activeCount++;
            } else {
                inactiveCount++;
            }
        }

        // KPI supplémentaires
        double participationRate = (totalAccepted == 0) ? 0 : (activeCount * 100.0 / totalAccepted);

        // Remplir la map
        stats.put("totalAccepted", totalAccepted);
        stats.put("active", activeCount);
        stats.put("inactive", inactiveCount);
        stats.put("participationRate", Math.round(participationRate * 100.0) / 100.0); // arrondi 2 décimales

        return stats;
    }


@Override

public Map<String, Object> getRevenuEtContrats(Long challengeId) {
    // 1️⃣ Charger tous les classements du challenge
    List<Classement> classements = classementRepository.findByChallengeId(challengeId);

    int totalContratsAgents = 0;
    int totalContratsSalaries = 0;
    double totalRevenuAgents = 0;
    double totalRevenuSalaries = 0;

    for (Classement c : classements) {
        if (c.getRole() != null) {
            String role = c.getRole().trim().toLowerCase();

            if (role.equals("agent")) {
                totalContratsAgents += c.getNombreContrats();
                totalRevenuAgents += c.getTotalPrime();
            }
            else if (role.equals("salarie")) {
                totalContratsSalaries += c.getNombreContrats();
                totalRevenuSalaries += c.getTotalPrime();
            }
        }
    }

    // 3️⃣ Faire un map résultat
    Map<String, Object> result = new HashMap<>();
    result.put("contratsAgents", totalContratsAgents);
    result.put("contratsSalaries", totalContratsSalaries);
    result.put("revenuTotal", totalRevenuAgents + totalRevenuSalaries);

    return result;
}




/***********************************************/
@Override
 public Map<String, Double> getRevenueByProduitForChallenge(Long challengeId) {
 // 1. Récupérer challenge
 Challenge challenge = challengeRepository.findById(challengeId)
 .orElseThrow(() -> new RuntimeException("Challenge not found"));

     LocalDate dateDebut = challenge.getDateDebut();
     LocalDate dateFin = challenge.getDateFin();

 // 2. Récupérer toutes les conditions du challenge
 List<Condition> conditions = conditionRepository.findByChallengeId(challengeId);

 // 3. Récupérer la liste de produits de toutes les conditions (sans doublons)
 Set<Produit> produits = conditions.stream()
 .flatMap(c -> c.getProduits().stream())
 .collect(Collectors.toSet());

    for (Produit produit : produits) {
        System.out.println("ID : " + produit.getId());
        System.out.println("Nom : " + produit.getName());

        System.out.println("-------------------");
    }

 // 4. Récupérer les transactions entre dateDebut et dateFin
     List<SaleTransactions> transactions = transactionRepository.findAll().stream()
             .filter(t -> !t.getDateTransaction().isBefore(challenge.getDateDebut()))
             .filter(t -> !t.getDateTransaction().isAfter(challenge.getDateFin()))

             .toList();
    for (SaleTransactions produit :transactions ) {
        System.out.println("ID : " + produit.getId());
        System.out.println("Nom : " + produit.getProduit());


    }

 // 5. Filtrer les transactions pour garder uniquement celles dont le produit est dans la liste
    // 1. Extraire les noms des produits liés au challenge
    Set<String> produitNoms = produits.stream()
            .map(Produit::getName)
            .collect(Collectors.toSet());

    System.out.println("Produits du challenge : " + produitNoms);

// 2. Filtrer les transactions par nom de produit
    List<SaleTransactions> filteredTransactions = transactions.stream()
            .filter(t -> produitNoms.contains(t.getProduit()))
            .collect(Collectors.toList());

    System.out.println("Transactions filtrées : " + filteredTransactions.size());
    for (SaleTransactions tr : filteredTransactions) {
        System.out.println("Transaction ID : " + tr.getId());
        System.out.println("Produit : " + tr.getProduit());
    }


    // 6. Regrouper par produit et sommer la prime
 Map<String, Double> revenueByProduit = filteredTransactions.stream()
 .collect(Collectors.groupingBy(
 t -> t.getProduit(),  // clé = nom du produit
 Collectors.summingDouble(t -> t.getPrime())
 ));

 return revenueByProduit;
 }
@Override

    public List<Classement> getTopNByChallengeAndRole(Long challengeId, String role, int n) {
    System.out.println(challengeId+"--"+role+"---"+n);
        Pageable pageable = PageRequest.of(0, n, Sort.by(Sort.Direction.DESC, "score"));
        return classementRepository.findByChallengeIdAndRole(challengeId, role, pageable).getContent();
    }


}



