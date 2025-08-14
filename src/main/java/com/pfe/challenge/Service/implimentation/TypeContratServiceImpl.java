package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.TypeContrat;
import com.pfe.challenge.Repository.TypeContratRepository;
import com.pfe.challenge.Service.TypeContratService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TypeContratServiceImpl implements TypeContratService {
    @Autowired
        private TypeContratRepository typeContratRepository;

        // Récupérer tous les types de contrats
    @Override
        public List<TypeContrat> getAll() {
            return typeContratRepository.findAll();
        }

        // Récupérer un type de contrat par ID
        @Override
    public Optional<TypeContrat> getById(Long id) {
            return typeContratRepository.findById(id);
        }

        // Créer un nouveau type de contrat
        @Override
        public TypeContrat create(TypeContrat typeContrat) {
            if (typeContrat.getLibelle() == null || typeContrat.getLibelle().trim().isEmpty()) {
                throw new IllegalArgumentException("Le nom du type de contrat ne peut pas être vide");
            }
            return typeContratRepository.save(typeContrat);
        }

        // Mettre à jour un type de contrat existant
        @Override
        public TypeContrat update(Long id, TypeContrat typeContrat) {
            Optional<TypeContrat> existing = typeContratRepository.findById(id);
            if (existing.isPresent()) {
                TypeContrat updated = existing.get();
                updated.setLibelle(typeContrat.getLibelle());
                return typeContratRepository.save(updated);
            } else {
                throw new RuntimeException("TypeContrat with ID " + id + " not found");
            }
        }

        // Supprimer un type de contrat
        @Override
        public void delete(Long id) {
            if (typeContratRepository.existsById(id)) {
                typeContratRepository.deleteById(id);
            } else {
                throw new RuntimeException("TypeContrat with ID " + id + " not found");
            }
        }
    }
