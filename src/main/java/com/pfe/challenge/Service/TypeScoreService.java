package com.pfe.challenge.Service;

import com.pfe.challenge.Model.TypeScore;

import java.util.List;

public interface TypeScoreService {

    public List<TypeScore> getAll();
    public TypeScore save(TypeScore typeScore);
    public TypeScore getById(Long id);
    public void delete(Long id);

}
