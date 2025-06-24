package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.*;
import com.pfe.challenge.Repository.ChallengeRepository;
import com.pfe.challenge.Repository.RolePalierRepository;
import com.pfe.challenge.Service.RolePalierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolePalierServiceImpl implements RolePalierService {

    @Autowired
    private RolePalierRepository rolePalierRepository;

    @Autowired
    private ChallengeRepository challengeRepository;

    @Override
    public RolePalier create(Long challengeId, RolePalier rolePalier) {
        Challenge challenge = challengeRepository.findById(challengeId)
                .orElseThrow(() -> new RuntimeException("Challenge not found"));
        rolePalier.setChallenge(challenge);
        return rolePalierRepository.save(rolePalier);
    }

    @Override
    public List<RolePalier> getByChallenge(Long challengeId) {
        return rolePalierRepository.findByChallengeId(challengeId);
    }

    @Override
    public RolePalier getById(Long id) {
        return rolePalierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("RolePalier not found"));
    }

    @Override
    public RolePalier update(Long id, RolePalier rolePalier) {
        rolePalier.setId(id);
        return rolePalierRepository.save(rolePalier);
    }

    @Override
    public void delete(Long id) {
        rolePalierRepository.deleteById(id);
    }

    @Override
    public RolePalier saveDetails(Long rolePalierId, RolePalier details) {
        RolePalier rp = rolePalierRepository.findById(rolePalierId)
                .orElseThrow(() -> new RuntimeException("RolePalier not found"));

        rp.getPalierClassements().clear();
        rp.getPalierIntervalles().clear();
        rp.getCommissions().clear();

        for (PalierClassement pc : details.getPalierClassements()) {
            pc.setRolePalier(rp);
            rp.getPalierClassements().add(pc);
        }

        for (PalierIntervalle pi : details.getPalierIntervalles()) {
            pi.setRolePalier(rp);
            rp.getPalierIntervalles().add(pi);
        }

        for (PalierCommission c : details.getCommissions()) {
            c.setRolePalier(rp);
            rp.getCommissions().add(c);
        }

        return rolePalierRepository.save(rp);
    }
}