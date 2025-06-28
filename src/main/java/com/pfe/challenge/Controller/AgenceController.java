package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Agence;
import com.pfe.challenge.Service.AgenceService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agences") // ✅ Un seul RequestMapping
@CrossOrigin(origins = "http://localhost:4200")
public class AgenceController {

    @Autowired
    private AgenceService agenceService;

    @PostMapping("/{regionId}")
    public Agence createAgence(@PathVariable Long regionId, @RequestBody Agence agence) {
        return agenceService.saveAgence(regionId, agence);
    }

    @PutMapping("/{id}/{regionId}")
    public Agence updateAgence(@PathVariable Long id, @PathVariable Long regionId, @RequestBody Agence agence) {
        return agenceService.updateAgence(id, regionId, agence);
    }

    @GetMapping
    public List<Agence> getAllAgences() {
        return agenceService.getAllAgences();
    }

    @GetMapping("/{id}")
    public Agence getAgenceById(@PathVariable Long id) {
        return agenceService.getAgenceById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteAgence(@PathVariable Long id) {
        agenceService.deleteAgence(id);
        return "Agence supprimée avec succès pour id : " + id;
    }
}
