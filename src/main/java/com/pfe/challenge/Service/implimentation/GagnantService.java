package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.*;
import com.pfe.challenge.Repository.*;
import com.pfe.challenge.Service.ChallengeStatistiqueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GagnantService {

    @Autowired
    private ParticipantRepository participantRepository;
    @Autowired private ListeGagnantAgentRepository agentRepo;
    @Autowired private ListeGagnantSalarieRepository salarieRepo;
    @Autowired private ListeGagnantChefAgenceRepository chefAgenceRepo;
    @Autowired private ListeGagnantChefRegionRepository chefRegionRepo;
    @Autowired private ConditionGainRepository conditionRepository;
@Autowired private ChallengeStatistiqueService chellengsta;
    @Autowired
    private ChallengeRepository challengeRepository;
    public void enregistrerGagnants( String challengeName) {

        Map<String, List<StatistiqueParticipant>> stats = chellengsta.calculerStatistiques(challengeName);
        Challenge challenge = challengeRepository.findByName(challengeName)
                .orElseThrow(() -> new RuntimeException("Challenge non trouvé"));
        Long challengeId = challenge.getId();
        agentRepo.deleteAllByChallengeId(challengeId);
        salarieRepo.deleteAllByChallengeId(challengeId);
        chefAgenceRepo.deleteAllByChallengeId(challengeId);
        chefRegionRepo.deleteAllByChallengeId(challengeId);

        List<ConditionGain> conditions = conditionRepository.findByChallengeId(challengeId);

        enregistrerParRole("AGENT", stats.get("AGENT"), conditions);
        enregistrerParRole("SALARIE", stats.get("SALARIE"), conditions);
        enregistrerParRole("CHEF_AGENCE", stats.get("CHEF_AGENCE"), conditions);
        enregistrerParRole("CHEF_REGION", stats.get("CHEF_REGION"), conditions);
    }

    private void enregistrerParRole(String role, List<StatistiqueParticipant> participants, List<ConditionGain> conditions) {
        if (participants == null) return;

        ConditionGain condition = conditions.stream()
                .filter(c -> c.getRole().equals(role))
                .findFirst().orElse(null);

        if (condition == null) return;

        // ✅ Étape 1 : filtrer les éligibles
        List<StatistiqueParticipant> eligibles = participants.stream()
                .filter(stat -> stat.getNombreContrats() >= condition.getNbrContrat()
                        && stat.getTotalPrime() >= condition.getPrime())
                .sorted(Comparator.comparingInt(StatistiqueParticipant::getScore).reversed()) // trier par score décroissant
                .collect(Collectors.toList());

        // ✅ Étape 2 : assigner rang selon classement
        int rang = 1;
        for (StatistiqueParticipant stat : eligibles) {
            Optional<Participant> opt = participantRepository.findByCodePar(stat.getCodePar());
            if (opt.isPresent()) {
                Participant p = opt.get();

                switch (role) {
                    case "AGENT" -> {
                        ListeGagnantAgent g = new ListeGagnantAgent();
                        remplirGagnant(g, stat, p, rang);
                        agentRepo.save(g);
                    }
                    case "SALARIE" -> {
                        ListeGagnantSalarie g = new ListeGagnantSalarie();
                        remplirGagnant(g, stat, p, rang);
                        salarieRepo.save(g);
                    }
                    case "CHEF_AGENCE" -> {
                        ListeGagnantChefAgence g = new ListeGagnantChefAgence();
                        remplirGagnant(g, stat, p, rang);
                        chefAgenceRepo.save(g);
                    }
                    case "CHEF_REGION" -> {
                        ListeGagnantChefRegion g = new ListeGagnantChefRegion();
                        remplirGagnant(g, stat, p, rang);
                        chefRegionRepo.save(g);
                    }
                }
                rang++;
            }
        }
    }

    private void remplirGagnant(Object gagnant, StatistiqueParticipant stat, Participant p, int rang) {
        if (gagnant instanceof ListeGagnantAgent a) {
            a.setCodePar(stat.getCodePar());
            a.setNombreContrats(stat.getNombreContrats());
            a.setTotalPrime(stat.getTotalPrime());
            a.setScore(stat.getScore());
            a.setChallengeId(stat.getChallengeId());
            a.setEmail(p.getEmail());
            a.setNom(p.getNom());
            a.setAgence(p.getAgence());
            a.setRegion(p.getRegion().getName());
            a.setRang(rang);
        }
        if (gagnant instanceof ListeGagnantSalarie a) {
            a.setCodePar(stat.getCodePar());
            a.setNombreContrats(stat.getNombreContrats());
            a.setTotalPrime(stat.getTotalPrime());
            a.setScore(stat.getScore());
            a.setChallengeId(stat.getChallengeId());
            a.setEmail(p.getEmail());
            a.setNom(p.getNom());
            a.setAgence(p.getAgence());
            a.setRegion(p.getRegion().getName());
            a.setRang(rang);
        }
        if (gagnant instanceof ListeGagnantChefAgence a) {
            a.setCodePar(stat.getCodePar());
            a.setNombreContrats(stat.getNombreContrats());
            a.setTotalPrime(stat.getTotalPrime());
            a.setScore(stat.getScore());
            a.setChallengeId(stat.getChallengeId());
            a.setEmail(p.getEmail());
            a.setNom(p.getNom());
            a.setAgence(p.getAgence());
            a.setRegion(p.getRegion().getName());
            a.setRang(rang);
        }
        if (gagnant instanceof ListeGagnantChefRegion a) {
            a.setCodePar(stat.getCodePar());
            a.setNombreContrats(stat.getNombreContrats());
            a.setTotalPrime(stat.getTotalPrime());
            a.setScore(stat.getScore());
            a.setChallengeId(stat.getChallengeId());
            a.setEmail(p.getEmail());
            a.setNom(p.getNom());
            a.setAgence(p.getAgence());
            a.setRegion(p.getRegion().getName());
            a.setRang(rang);
        }
    }
}

