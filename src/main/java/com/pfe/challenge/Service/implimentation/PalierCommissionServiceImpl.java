package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.PalierCommission;
import com.pfe.challenge.Model.RolePaliers;
import com.pfe.challenge.Repository.PalierCommissionRepository;
import com.pfe.challenge.Repository.RolePalierRepository;
import com.pfe.challenge.Service.PalierCommissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PalierCommissionServiceImpl implements PalierCommissionService {

    @Autowired
    private PalierCommissionRepository commissionRepository;

    @Autowired
    private RolePalierRepository rolePalierRepository;

    @Override
    public PalierCommission create(Long rolePalierId, PalierCommission commission) {
        RolePaliers rp = rolePalierRepository.findById(rolePalierId)
                .orElseThrow(() -> new RuntimeException("RolePalier not found"));
        commission.setRolePalier(rp);
        return commissionRepository.save(commission);
    }

    @Override
    public List<PalierCommission> getByRolePalier(Long rolePalierId) {
        return commissionRepository.findByRolePalierId(rolePalierId);
    }

    @Override
    public PalierCommission getById(Long id) {
        return commissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commission not found"));
    }

    @Override
    public PalierCommission update(Long id, PalierCommission commission) {
        commission.setId(id);
        return commissionRepository.save(commission);
    }

    @Override
    public void delete(Long id) {
        commissionRepository.deleteById(id);
    }
}
