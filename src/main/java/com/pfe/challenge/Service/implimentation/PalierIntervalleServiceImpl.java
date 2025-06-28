package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.PalierIntervalle;
import com.pfe.challenge.Model.RolePaliers;
import com.pfe.challenge.Repository.PalierIntervalleRepository;
import com.pfe.challenge.Repository.RolePalierRepository;
import com.pfe.challenge.Service.PalierIntervalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PalierIntervalleServiceImpl implements PalierIntervalleService {

    @Autowired
    private PalierIntervalleRepository palierIntervalleRepository;

    @Autowired
    private RolePalierRepository rolePalierRepository;

    @Override
    public PalierIntervalle create(Long rolePalierId, PalierIntervalle pi) {
        RolePaliers rp = rolePalierRepository.findById(rolePalierId)
                .orElseThrow(() -> new RuntimeException("RolePalier not found"));
        pi.setRolePalier(rp);
        return palierIntervalleRepository.save(pi);
    }

    @Override
    public List<PalierIntervalle> getByRolePalier(Long rolePalierId) {
        return palierIntervalleRepository.findByRolePalierId(rolePalierId);
    }

    @Override
    public PalierIntervalle getById(Long id) {
        return palierIntervalleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("PalierIntervalle not found"));
    }

    @Override
    public PalierIntervalle update(Long id, PalierIntervalle pi) {
        pi.setId(id);
        return palierIntervalleRepository.save(pi);
    }

    @Override
    public void delete(Long id) {
        palierIntervalleRepository.deleteById(id);
    }
}
