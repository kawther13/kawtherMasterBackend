package com.pfe.challenge.Service;

import com.pfe.challenge.Model.RolePalier;

import java.util.List;

public interface RolePalierService {

    RolePalier create(Long challengeId, RolePalier rolePalier);

    List<RolePalier> getByChallenge(Long challengeId);

    RolePalier getById(Long id);

    RolePalier update(Long id, RolePalier rolePalier);

    void delete(Long id);

    RolePalier saveDetails(Long rolePalierId, RolePalier details);
}
