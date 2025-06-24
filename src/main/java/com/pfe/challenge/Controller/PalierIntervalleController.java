package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.PalierIntervalle;
import com.pfe.challenge.Service.PalierIntervalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/palierIntervalles")
@CrossOrigin(origins = "http://localhost:4200")
public class PalierIntervalleController {
    @Autowired
    private PalierIntervalleService palierIntervalleService;

    @PostMapping("/{rolePalierId}")
    public ResponseEntity<PalierIntervalle> create(@PathVariable Long rolePalierId, @RequestBody PalierIntervalle pi) {
        return ResponseEntity.ok(palierIntervalleService.create(rolePalierId, pi));
    }

    @GetMapping("/byRolePalier/{rolePalierId}")
    public ResponseEntity<List<PalierIntervalle>> getByRolePalier(@PathVariable Long rolePalierId) {
        return ResponseEntity.ok(palierIntervalleService.getByRolePalier(rolePalierId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PalierIntervalle> getById(@PathVariable Long id) {
        return ResponseEntity.ok(palierIntervalleService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PalierIntervalle> update(@PathVariable Long id, @RequestBody PalierIntervalle pi) {
        return ResponseEntity.ok(palierIntervalleService.update(id, pi));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        palierIntervalleService.delete(id);
        return ResponseEntity.ok().build();
    }
}
