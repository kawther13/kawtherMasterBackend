package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.PalierClassement;
import com.pfe.challenge.Model.RolePaliers;
import com.pfe.challenge.Repository.PalierClassementRepository;
import com.pfe.challenge.Repository.RolePalierRepository;
import com.pfe.challenge.Service.PalierClassementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PalierClassementServiceImpl implements PalierClassementService {

    @Autowired
    private PalierClassementRepository palierClassementRepository;

    @Autowired
    private RolePalierRepository rolePalierRepository;

    @Override
    public PalierClassement create(Long rolePalierId, PalierClassement pc) {
        RolePaliers rp = rolePalierRepository.findById(rolePalierId)
                .orElseThrow(() -> new RuntimeException("RolePalier not found"));
        pc.setRolePalier(rp);
        return palierClassementRepository.save(pc);
    }

    @Override
    public List<PalierClassement> getByRolePalier(Long rolePalierId) {
        return palierClassementRepository.findByRolePalierId(rolePalierId);
    }

    @Override
    public PalierClassement getById(Long id) {
        return palierClassementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("PalierClassement not found"));
    }

    @Override
    public PalierClassement update(Long id, PalierClassement pc) {
        pc.setId(id);
        return palierClassementRepository.save(pc);
    }

    @Override
    public void delete(Long id) {
        palierClassementRepository.deleteById(id);
    }
}
