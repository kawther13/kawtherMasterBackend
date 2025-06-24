package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Pack;
import com.pfe.challenge.Model.Produit;
import com.pfe.challenge.Model.Region;
import com.pfe.challenge.Repository.PackRepository;
import com.pfe.challenge.Repository.ProduitRepository;
import com.pfe.challenge.Repository.RegionRepository;
import com.pfe.challenge.Service.ProduitService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class ProduitServiceImpl implements ProduitService {

    @Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private PackRepository packRepository;

    @Override

    public Produit saveProduit(Produit produitPayload) {
        // Vérifier nom unique
        if (produitRepository.existsByName(produitPayload.getName())) {
            throw new RuntimeException("Produit name already exists");
        }

        Produit produit = new Produit();
        produit.setName(produitPayload.getName());

        // Associer les packs existants
        List<Pack> existingPacks = new ArrayList<>();
        if (produitPayload.getPacks() != null) {
            for (Pack p : produitPayload.getPacks()) {
                Pack packFromDb = packRepository.findById(p.getId())
                        .orElseThrow(() -> new RuntimeException("Pack not found with id " + p.getId()));
                existingPacks.add(packFromDb);
            }
        }

        produit.setPacks(existingPacks);
        return produitRepository.save(produit);
    }


    @Override
    public Produit getProduitById(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit not found with id " + id));
    }

    @Override
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    @Override
    public Produit updateProduit(Long id, Produit produitPayload) {
        Produit existing = getProduitById(id);
        existing.setName(produitPayload.getName());
        // ⚠️ Gestion update packs : à définir selon ton use-case
        return produitRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteProduit(Long id) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        // 🔑 Détacher tous les Packs pour supprimer proprement la jointure
        produit.getPacks().clear();

        // Maintenant, supprimer le produit
        produitRepository.delete(produit);
    }
}