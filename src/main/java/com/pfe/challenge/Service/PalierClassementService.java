package com.pfe.challenge.Service;

import com.pfe.challenge.Model.PalierClassement;


import java.util.List;

public interface PalierClassementService {
    PalierClassement create(Long rolePalierId, PalierClassement pc);

    List<PalierClassement> getByRolePalier(Long rolePalierId);

    PalierClassement getById(Long id);

    PalierClassement update(Long id, PalierClassement pc);

    void delete(Long id);
}

