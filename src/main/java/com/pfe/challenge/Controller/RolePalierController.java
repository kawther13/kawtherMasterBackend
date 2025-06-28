package com.pfe.challenge.Controller;


import com.pfe.challenge.Model.RolePaliers;

import com.pfe.challenge.Service.RolePalierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/rolePaliers")
@CrossOrigin(origins = "http://localhost:4200")
public class RolePalierController {

    @Autowired
    private RolePalierService rolePalierService;
    @PostMapping(value = "/{challengeId}", consumes = "application/json", produces = "application/json")
    public ResponseEntity<?> create(@PathVariable Long challengeId, @RequestBody RolePaliers rolePalier) {
        return ResponseEntity.ok(rolePalierService.create(challengeId, rolePalier));
        // Instead of just returning the input rolePalier
    }

    @GetMapping("/byChallenge/{challengeId}")
    public ResponseEntity<List<RolePaliers>> getByChallenge(@PathVariable Long challengeId) {
        return ResponseEntity.ok(rolePalierService.getByChallenge(challengeId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RolePaliers> getById(@PathVariable Long id) {
        return ResponseEntity.ok(rolePalierService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RolePaliers> update(@PathVariable Long id, @RequestBody RolePaliers rolePalier) {
        return ResponseEntity.ok(rolePalierService.update(id, rolePalier));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        rolePalierService.delete(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{rolePalierId}/saveDetails")
    public ResponseEntity<RolePaliers> saveDetails(@PathVariable Long rolePalierId, @RequestBody RolePaliers details) {
        return ResponseEntity.ok(rolePalierService.saveDetails(rolePalierId, details));
    }
}

