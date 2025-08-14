package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Classement;
import com.pfe.challenge.Model.Participant;
import com.pfe.challenge.Model.StatistiqueParticipant;
import com.pfe.challenge.Repository.ClassementRepository;
import com.pfe.challenge.Repository.ParticipantRepository;
import com.pfe.challenge.Service.ChallengeStatistiqueService;
import com.pfe.challenge.Service.ClassementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ClassementServiceImpl implements ClassementService {
    @Autowired
    private ParticipantRepository participantRepository;

    @Autowired
    private ClassementRepository classementRepository;

    @Autowired
    private ChallengeStatistiqueService challengeStatistiqueService;

    public void enregistrerClassement(String challengeName) {
        // 🔹 1. Calculer les statistiques des participants groupées par rôle
        Map<String, List<StatistiqueParticipant>> statsParRole =
                challengeStatistiqueService.calculerStatistiques(challengeName);



// Parcourir chaque rôle
        for (Map.Entry<String, List<StatistiqueParticipant>> entry : statsParRole.entrySet()) {
            String role = entry.getKey();
            List<StatistiqueParticipant> stats = entry.getValue();

            System.out.println("==== Rôle : " + role + " ====");

            // Parcourir les statistiques du rôle
            for (StatistiqueParticipant stat : stats) {
                System.out.println("CodePar : " + stat.getCodePar());
                System.out.println("Nom : " + stat.getScore());
                System.out.println("Nombre de contrats : " + stat.getNombreContrats());
                System.out.println("Prime totale : " + stat);
                System.out.println("----------------------");
            }
        }


        // 🔹 2. Récupérer challengeId à partir d'une statistique si possible
        Long challengeId = statsParRole.values().stream()
                .flatMap(List::stream)
                .findFirst()
                .map(StatistiqueParticipant::getChallengeId)
                .orElse(null);

        // 🔹 3. Supprimer les anciens classements de ce challenge
        classementRepository.deleteByChallengeId(challengeId);

        // 🔹 4. Parcourir chaque rôle (AGENT, SALARIE, etc.)
        for (Map.Entry<String, List<StatistiqueParticipant>> entry : statsParRole.entrySet()) {
            String role = entry.getKey(); // Exemple : AGENT
            List<StatistiqueParticipant> stats = entry.getValue();

            // 🔹 5. Trier par score décroissant
            stats.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));
            int rang = 1;

            // 🔹 6. Parcourir les participants du rôle
            for (StatistiqueParticipant stat : stats) {
                String codePar = stat.getCodePar();

                // 🔹 7. Chercher les infos depuis Participant (valable pour tous les rôles)
                Optional<Participant> optPar = participantRepository.findByCodePar(codePar);
                if (optPar.isPresent()) {
                    Participant p = optPar.get();

                    // 🔹 8. Remplir l'objet Classement
                    Classement classement = new Classement();
                    classement.setCodePar(codePar);
                    classement.setNombreContrats(stat.getNombreContrats());
                    classement.setTotalPrime(stat.getTotalPrime());
                    classement.setScore(stat.getScore());
                    classement.setEmail(p.getEmail());
                    classement.setNom(p.getNom());
                    classement.setAgence(p.getAgence());
                    classement.setRegion(p.getRegion().getName());
                    classement.setChallengeId(challengeId);
                    classement.setRang(rang++);
                    classement.setRole(role); // Très utile pour filtrer par rôle dans le front

                    // 🔹 9. Enregistrer dans la base
                    classementRepository.save(classement);
                }
            }
        }
    }
}

