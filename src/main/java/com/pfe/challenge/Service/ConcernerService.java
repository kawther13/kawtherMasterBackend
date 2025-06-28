package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Concerner;

import java.util.List;

public interface ConcernerService {
    Concerner saveConcerner(Concerner concerner);
    List<Concerner> getAllConcerners();
    Concerner getConcernerById(Long id);
    void deleteConcerner(Long id);
    public List<Concerner> getConcernersByChallengeId(Long challengeId);
}
