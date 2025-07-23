package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.*;
import com.pfe.challenge.Repository.*;
import com.pfe.challenge.Service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl  implements DashboardService {
    @Autowired
    private ChallengeRepository challengeRepository;

    @Autowired
    private ParticipationRepository participationRepository;
    @Autowired
    private ParticipantRepository participantRepository;

    @Autowired
    private ListeGagnantAgentRepository gagnantAgentRepository;

    @Autowired
    private ListeGagnantSalarieRepository gagnantSalarieRepository;
    @Autowired
    private ListeGagnantChefRegionRepository chefRegionRepo;

    @Autowired
    private  ClassementRepository classementRepository ;
@Override
    public Map<String, Object> getStatsByChallengeName(String challengeName) {
        Challenge challenge = challengeRepository.findByName(challengeName)
                .orElseThrow(() -> new RuntimeException("Challenge non trouvé"));

        Long challengeId = challenge.getId();

        // ✅ Nombre d'agents et de salariés participants
        List<Participation> participations = participationRepository.findByChallengeId(challengeId);
    List<Participation> participantsAcceptes = participations.stream()
            .filter(p -> "ACCEPTE".equalsIgnoreCase(p.getEtat()))
            .toList();
    long nbAgents = participantsAcceptes.stream()
            .filter(p -> "AGENT".equalsIgnoreCase(p.getRole()))
            .count();

    long nbSalaries = participantsAcceptes.stream()
            .filter(p -> "SALARIE".equalsIgnoreCase(p.getRole()))
            .count();

        // ✅ Récupérer tous les gagnants (agent + salarié) de ce challenge
    List<Classement> classements = classementRepository.findByChallengeId(challengeId);

    // 🔹 2. Initialiser les listes par rôle
    List<Classement> agents = new ArrayList<>();
    List<Classement> salaries = new ArrayList<>();

    // 🔹 3. Charger tous les participants (optimisation possible avec Map)
    List<Participant> participants = participantRepository.findAll();
    Map<String, Participant> mapParticipant = participants.stream()
            .collect(Collectors.toMap(Participant::getCodePar, Function.identity()));

    // 🔹 4. Parcourir les classements et affecter selon le rôle du participant
    for (Classement classement : classements) {
        Participant participant = mapParticipant.get(classement.getCodePar());

        if (participant != null) {
            String role = participant.getRole();

            if ("AGENT".equalsIgnoreCase(role)) {
                agents.add(classement);
            } else if ("SALARIE".equalsIgnoreCase(role)) {
                salaries.add(classement);
            }
            // Ajoute ici d'autres rôles si nécessaire
        }
    }
        int totalContrats = agents.stream().mapToInt(Classement::getNombreContrats).sum()
                + salaries.stream().mapToInt(Classement::getNombreContrats).sum();

        double totalRevenu = agents.stream().mapToDouble(Classement::getTotalPrime).sum()
                + salaries.stream().mapToDouble(Classement::getTotalPrime).sum();

        // ✅ Réponse JSON
        Map<String, Object> result = new HashMap<>();
        result.put("nbAgents", nbAgents);
        result.put("nbSalaries", nbSalaries);
        result.put("nbContrats", totalContrats);
        result.put("revenuTotal", totalRevenu);

        return result;
    }
    @Override
    public Map<String, Double> getRevenuParRegionChef(String challengeName) {
        Challenge challenge = challengeRepository.findByName(challengeName)
                .orElseThrow(() -> new RuntimeException("Challenge non trouvé"));
        List<ListeGagnantChefRegion> gagnants = chefRegionRepo.findByChallengeId(challenge.getId());

        return gagnants.stream()
                .collect(Collectors.groupingBy(
                        ListeGagnantChefRegion::getRegion,
                        Collectors.summingDouble(ListeGagnantChefRegion::getTotalPrime)
                ));
    }

    @Override
    public List<Map<String, Object>> getStatistiquesParChallenge(Long codePar) {
    Optional<Participant> p =participantRepository.findById( codePar);
        List<Classement> classements = classementRepository.findByCodePar(p.get().getCodePar());

        return classements.stream()
                .map(c -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("challengeId", c.getChallengeId());
                    Optional<Challenge> ch = challengeRepository.findById( c.getChallengeId());
                    map.put("challengeName",ch.get().getName());
                    map.put("nombreContrats", c.getNombreContrats());
                    map.put("totalPrime", c.getTotalPrime());
                    map.put("score", c.getScore());
                    map.put("rang", c.getRang());
                    return map;
                })
                .collect(Collectors.toList());
    }
    @Override

    public List<Challenge> getChallengeEnCours() {
        LocalDate today = LocalDate.now();
        return challengeRepository.findAll()
                .stream()
                .filter(c ->
                        (c.getDateDebut().isBefore(today) || c.getDateDebut().isEqual(today)) &&
                                (c.getDateFin().isAfter(today) || c.getDateFin().isEqual(today)) // inclure le dernier jour
                )
                .collect(Collectors.toList());
    }
    @Override
    public List<Map<String, Object>> getRevenuTotalParChallengeEnCours() {
        LocalDate today = LocalDate.now();

        // 1. Récupérer les challenges en cours
        List<Challenge> challengesEnCours = challengeRepository.findAll()
                .stream()
                .filter(c ->
                        !c.getDateDebut().isAfter(today) &&
                                !c.getDateFin().isBefore(today)
                )
                .collect(Collectors.toList());

        List<Map<String, Object>> resultats = new ArrayList<>();

        for (Challenge challenge : challengesEnCours) {
            Long challengeId = challenge.getId();
            String challengeName = challenge.getName();

            // 2. Récupérer les classements associés
            List<Classement> classements = classementRepository.findByChallengeId(challengeId)
                    .stream()
                    .filter(c -> "AGENT".equalsIgnoreCase(c.getRole()) || "SALARIE".equalsIgnoreCase(c.getRole()))
                    .collect(Collectors.toList());

            // 3. Calcul du revenu total
            double revenuTotal = classements.stream()
                    .mapToDouble(Classement::getTotalPrime)
                    .sum();

            // 4. Stocker dans une Map
            Map<String, Object> map = new HashMap<>();
            map.put("challengeName", challengeName);
            map.put("revenuTotal", revenuTotal);

            resultats.add(map);
        }

        return resultats;
    }

}

