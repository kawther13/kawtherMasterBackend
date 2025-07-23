package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.*;
import com.pfe.challenge.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GainAttributionService {

    @Autowired private RolePalierRepository rolePalierRepository;
    @Autowired private ChallengeRepository challengeRepository;

    @Autowired private ListeGagnantAgentRepository agentRepository;
    @Autowired private ListeGagnantSalarieRepository salarieRepository;
    @Autowired private ListeGagnantChefAgenceRepository chefAgenceRepository;
    @Autowired private ListeGagnantChefRegionRepository chefRegionRepository;

    @Autowired private GainAgentRepository gainAgentRepository;
    @Autowired private GainSalarieRepository gainSalarieRepository;
    @Autowired private GainChefAgenceRepository gainChefAgenceRepository;
    @Autowired private GainChefRegionRepository gainChefRegionRepository;
    @Autowired
    private GagnantService gagnantService;
    public void attribuerGainsParRole(Long challengeId) {
        Challenge challenge = challengeRepository.findById(challengeId)
                .orElseThrow(() -> new RuntimeException("Challenge non trouvé"));
        gagnantService.enregistrerGagnants(challenge.getName());
        gainAgentRepository.deleteByChallengeId(challengeId);
        gainSalarieRepository.deleteByChallengeId(challengeId);
        gainChefAgenceRepository.deleteByChallengeId(challengeId);
        gainChefRegionRepository.deleteByChallengeId(challengeId);
        List<RolePaliers> roles = rolePalierRepository.findByChallengeId(challengeId);

        for (RolePaliers rolePalier : roles) {
            String role = rolePalier.getRole();
            String typeGain = rolePalier.getTypeGain();

            if (role.equals("AGENT")) {
                List<ListeGagnantAgent> agents = agentRepository.findByChallengeId(challengeId);
                for (ListeGagnantAgent g : agents) {
                    double gain = calculerGainSelonType(g.getRang(), g.getScore(), g.getTotalPrime(), typeGain, rolePalier);
                    GainAgent ga = new GainAgent(null, g.getCodePar(), g.getNombreContrats(), g.getTotalPrime(), g.getScore(),
                            g.getEmail(), g.getNom(), g.getAgence(), g.getRegion(), g.getChallengeId(), g.getRang(), gain);

                    gainAgentRepository.save(ga);
                }

            } else if (role.equals("SALARIE")) {
                List<ListeGagnantSalarie> salaries = salarieRepository.findByChallengeId(challengeId);
                System.out.println((salaries));
                for (ListeGagnantSalarie g : salaries) {
                    double gain = calculerGainSelonType(g.getRang(), g.getScore(), g.getTotalPrime(), typeGain, rolePalier);
                    GainSalarie gs = new GainSalarie(null, g.getCodePar(), g.getNombreContrats(), g.getTotalPrime(), g.getScore(),
                            g.getEmail(), g.getNom(), g.getAgence(), g.getRegion(), g.getChallengeId(), g.getRang(), gain);
                    gainSalarieRepository.save(gs);
                }

            } else if (role.equals("CHEF_AGENCE")) {
                List<ListeGagnantChefAgence> chefs = chefAgenceRepository.findByChallengeId(challengeId);
                for (ListeGagnantChefAgence g : chefs) {
                    double gain = calculerGainSelonType(g.getRang(), g.getScore(), g.getTotalPrime(), typeGain, rolePalier);
                    GainChefAgence gc = new GainChefAgence(null, g.getCodePar(), g.getNombreContrats(), g.getTotalPrime(), g.getScore(),
                            g.getEmail(), g.getNom(), g.getAgence(), g.getRegion(), g.getChallengeId(), g.getRang(), gain);
                    gainChefAgenceRepository.save(gc);
                }

            } else if (role.equals("CHEF_REGION")) {
                List<ListeGagnantChefRegion> chefs = chefRegionRepository.findByChallengeId(challengeId);
                for (ListeGagnantChefRegion g : chefs) {
                    double gain = calculerGainSelonType(g.getRang(), g.getScore(), g.getTotalPrime(), typeGain, rolePalier);
                    GainChefRegion gr = new GainChefRegion(null, g.getCodePar(), g.getNombreContrats(), g.getTotalPrime(), g.getScore(),
                            g.getEmail(), g.getNom(), g.getAgence(), g.getRegion(), g.getChallengeId(), g.getRang(), gain);
                    gainChefRegionRepository.save(gr);
                }
            }
        }
    }

    private double calculerGainSelonType(int rang, int score, double totalPrime, String typeGain, RolePaliers rolePalier) {
        if (typeGain.equals("classement")) {
            int cumul = 0;
            for (PalierClassement palier : rolePalier.getPalierClassements()) {
                cumul += palier.getNbr();
                if (rang <= cumul) return palier.getMontant();
            }
            return 0;

        } else if (typeGain.equals("palier")) {
            for (PalierIntervalle palier : rolePalier.getPalierIntervalles()) {
                if (score >= palier.getMin() && score <= palier.getMax()) {
                    return palier.getMontant();
                }
            }
            return 0;

        } else if (typeGain.equals("commission")) {
            for (PalierCommission c: rolePalier.getCommissions()) {
                if (score >= c.getMin() && score <= c.getMax()) {
                    return totalPrime * (c.getPourcentage() / 100.0);
                }
            }
            return 0;
        }

        return 0;
    }


/******** gain********/

    private Long getChallengeIdByName(String challengeName) {
        return challengeRepository.findByName(challengeName)
                .orElseThrow(() -> new RuntimeException("Challenge introuvable"))
                .getId();
    }

    public List<GainAgent> getGainsAgents(String challengeName) {
        return gainAgentRepository.findByChallengeId(getChallengeIdByName(challengeName));
    }

    public List<GainSalarie> getGainsSalaries(String challengeName) {
        return gainSalarieRepository.findByChallengeId(getChallengeIdByName(challengeName));
    }

    public List<GainChefAgence> getGainsChefsAgence(String challengeName) {
        return gainChefAgenceRepository.findByChallengeId(getChallengeIdByName(challengeName));
    }

    public List<GainChefRegion> getGainsChefsRegion(String challengeName) {
        return gainChefRegionRepository.findByChallengeId(getChallengeIdByName(challengeName));
    }
}
