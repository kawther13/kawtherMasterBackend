package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.TypeContrat;
import com.pfe.challenge.Service.TypeContratService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/type-contrats")
public class TypeContratController {

    @Autowired
    private TypeContratService typeContratService;

    // Récupérer tous les types de contrats
    @GetMapping
    public ResponseEntity<List<TypeContrat>> getAllTypeContrats() {
        List<TypeContrat> typeContrats = typeContratService.getAll();
        return ResponseEntity.ok(typeContrats);
    }

    // Récupérer un type de contrat par ID
    @GetMapping("/{id}")
    public ResponseEntity<TypeContrat> getTypeContratById(@PathVariable Long id) {
        Optional<TypeContrat> typeContrat = typeContratService.getById(id);
        return typeContrat.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Créer un nouveau type de contrat
    @PostMapping
    public ResponseEntity<TypeContrat> createTypeContrat(@RequestBody TypeContrat typeContrat) {
        try {
            TypeContrat created = typeContratService.create(typeContrat);
            return ResponseEntity.ok(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    // Mettre à jour un type de contrat
    @PutMapping("/{id}")
    public ResponseEntity<TypeContrat> updateTypeContrat(@PathVariable Long id, @RequestBody TypeContrat typeContrat) {
        try {
            TypeContrat updated = typeContratService.update(id, typeContrat);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Supprimer un type de contrat
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTypeContrat(@PathVariable Long id) {
        try {
            typeContratService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
