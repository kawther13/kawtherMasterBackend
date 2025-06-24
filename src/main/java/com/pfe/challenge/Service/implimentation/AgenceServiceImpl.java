package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Agence;
import com.pfe.challenge.Model.Region;
import com.pfe.challenge.Repository.AgenceRepository;
import com.pfe.challenge.Repository.RegionRepository;
import com.pfe.challenge.Service.AgenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgenceServiceImpl implements AgenceService {



        @Autowired
        private AgenceRepository agenceRepository;
    @Autowired
    private RegionRepository regionRepository;

    @Override
    public Agence saveAgence(Long regionId, Agence agence) {
        // Vérifie que la région existe
        Region region = regionRepository.findById(regionId)
                .orElseThrow(() -> new RuntimeException("Region non trouvée pour ID : " + regionId));

        // Injecte la région dans l'agence
        agence.setRegion(region);

        // Vérifie unicité
        if (agenceRepository.existsByCodeAgence(agence.getCodeAgence())) {
            throw new RuntimeException("Code agence déjà utilisé !");
        }

        // Sauve
        return agenceRepository.save(agence);
    }


    @Override
    public Agence updateAgence(Long id, Long regionId, Agence agence) {
        Agence existing = getAgenceById(id);

        Region region = regionRepository.findById(regionId)
                .orElseThrow(() -> new RuntimeException("Region non trouvée"));

        if (existing.getCodeAgence() != agence.getCodeAgence()
                && agenceRepository.existsByCodeAgence(agence.getCodeAgence())) {
            throw new RuntimeException("Code agence déjà utilisé");
        }

        existing.setCodeAgence(agence.getCodeAgence());
        existing.setMail(agence.getMail());
        existing.setTypeAgence(agence.getTypeAgence());
        existing.setNom(agence.getNom());
        existing.setRegion(region);

        return agenceRepository.save(existing);
    }

    @Override
        public List<Agence> getAllAgences() {
            return agenceRepository.findAll();
        }

        @Override
        public Agence getAgenceById(Long id) {
            return agenceRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Agence non trouvée pour id : " + id));
        }



    @Override
        public void deleteAgence(Long id) {
            agenceRepository.deleteById(id);
        }
    }