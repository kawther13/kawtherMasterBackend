package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Produit;
import com.pfe.challenge.Model.Region;

import java.util.List;

public interface ProduitService {
    Produit saveProduit(Produit produitPayload);
    Produit getProduitById(Long id);
    List<Produit> getAllProduits();
    Produit updateProduit(Long id, Produit produitPayload);
    void deleteProduit(Long id);
}
