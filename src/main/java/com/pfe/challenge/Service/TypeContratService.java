package com.pfe.challenge.Service;

import com.pfe.challenge.Model.TypeContrat;

import java.util.List;
import java.util.Optional;

public interface TypeContratService {

    public List<TypeContrat> getAll();
    public Optional<TypeContrat> getById(Long id);
    public TypeContrat create(TypeContrat typeContrat);
    public TypeContrat update(Long id, TypeContrat typeContrat);
    public void delete(Long id);


}
