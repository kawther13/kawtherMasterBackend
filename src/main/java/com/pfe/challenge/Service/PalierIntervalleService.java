package com.pfe.challenge.Service;

import com.pfe.challenge.Model.PalierIntervalle;


import java.util.List;

public interface PalierIntervalleService {
    PalierIntervalle create(Long rolePalierId, PalierIntervalle pi);

    List<PalierIntervalle> getByRolePalier(Long rolePalierId);

    PalierIntervalle getById(Long id);

    PalierIntervalle update(Long id, PalierIntervalle pi);

    void delete(Long id);
}
