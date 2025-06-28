package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Concerner;
import com.pfe.challenge.Repository.ConcernerRepository;
import com.pfe.challenge.Service.ConcernerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConcernerServiceImpl implements ConcernerService {

    @Autowired
    private ConcernerRepository concernerRepository;

    @Override
    public Concerner saveConcerner(Concerner concerner) {
        return concernerRepository.save(concerner);
    }

    @Override
    public List<Concerner> getAllConcerners() {
        return concernerRepository.findAll();
    }

    @Override
    public Concerner getConcernerById(Long id) {
        Optional<Concerner> optional = concernerRepository.findById(id);
        return optional.orElse(null);
    }

    @Override
    public void deleteConcerner(Long id) {
        concernerRepository.deleteById(id);
    }
    @Override
    public List<Concerner> getConcernersByChallengeId(Long challengeId) {
        return concernerRepository.findAllByChallengeId(challengeId);
    }
}
