package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.RolePalier;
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

    @PostMapping("/{challengeId}")
    public ResponseEntity<RolePalier> create(@PathVariable Long challengeId, @RequestBody RolePalier rolePalier) {
        return ResponseEntity.ok(rolePalierService.create(challengeId, rolePalier));
    }

    @GetMapping("/byChallenge/{challengeId}")
    public ResponseEntity<List<RolePalier>> getByChallenge(@PathVariable Long challengeId) {
        return ResponseEntity.ok(rolePalierService.getByChallenge(challengeId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RolePalier> getById(@PathVariable Long id) {
        return ResponseEntity.ok(rolePalierService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RolePalier> update(@PathVariable Long id, @RequestBody RolePalier rolePalier) {
        return ResponseEntity.ok(rolePalierService.update(id, rolePalier));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        rolePalierService.delete(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{rolePalierId}/saveDetails")
    public ResponseEntity<RolePalier> saveDetails(@PathVariable Long rolePalierId, @RequestBody RolePalier details) {
        return ResponseEntity.ok(rolePalierService.saveDetails(rolePalierId, details));
    }
}
