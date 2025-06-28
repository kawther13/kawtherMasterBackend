package com.pfe.challenge.Service;


import com.pfe.challenge.Model.RolePaliers;

import java.util.List;

public interface RolePalierService {

    RolePaliers create(Long challengeId, RolePaliers rolePalier);

    List<RolePaliers> getByChallenge(Long challengeId);

    RolePaliers getById(Long id);

    RolePaliers update(Long id, RolePaliers rolePalier);

    void delete(Long id);

    RolePaliers saveDetails(Long rolePalierId, RolePaliers details);
}