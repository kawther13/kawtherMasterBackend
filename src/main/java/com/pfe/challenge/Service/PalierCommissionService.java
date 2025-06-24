package com.pfe.challenge.Service;

import com.pfe.challenge.Model.PalierCommission;

import java.util.List;

public interface PalierCommissionService {


        PalierCommission create(Long rolePalierId, PalierCommission commission);

        List<PalierCommission> getByRolePalier(Long rolePalierId);

        PalierCommission getById(Long id);

        PalierCommission update(Long id, PalierCommission commission);

        void delete(Long id);
    }

