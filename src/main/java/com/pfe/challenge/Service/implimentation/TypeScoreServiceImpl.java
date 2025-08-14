package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.TypeScore;
import com.pfe.challenge.Repository.TypeScoreRepository;
import com.pfe.challenge.Service.TypeScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TypeScoreServiceImpl implements TypeScoreService {
    @Autowired
    private TypeScoreRepository typeScoreRepository;
@Override
    public List<TypeScore> getAll() {
        return typeScoreRepository.findAll();
    }
@Override
    public TypeScore save(TypeScore typeScore) {
        return typeScoreRepository.save(typeScore);
    }
@Override
    public TypeScore getById(Long id) {
        return typeScoreRepository.findById(id).orElse(null);
    }
@Override
    public void delete(Long id) {
        typeScoreRepository.deleteById(id);
    }
}
