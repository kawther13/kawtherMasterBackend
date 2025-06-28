package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Agence;


import java.util.List;

public interface AgenceService {
    Agence saveAgence(Long regionId, Agence agence);

    List<Agence> getAllAgences();

    Agence getAgenceById(Long id);

    Agence updateAgence(Long id, Long regionId, Agence agence);

    void deleteAgence(Long id);
}