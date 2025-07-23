package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.GainAgent;
import com.pfe.challenge.Model.GainChefAgence;
import com.pfe.challenge.Model.GainChefRegion;
import com.pfe.challenge.Model.GainSalarie;
import com.pfe.challenge.Service.implimentation.GainAttributionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gains")
@CrossOrigin(origins = "http://localhost:4200")
public class GainAttributionController {

    @Autowired
    private GainAttributionService gainAttributionService;

    @GetMapping("/execute/{id}")
    public ResponseEntity<String> executerGainPourChallenge(
            @PathVariable Long id
    ) {
        gainAttributionService.attribuerGainsParRole(id);
        return ResponseEntity.ok("✅ Attribution des gains exécutée pour le Challenge ID : " + id);
    }





    @GetMapping("/agents/{challengeName}")
    public ResponseEntity<List<GainAgent>> getGainsAgents(@PathVariable String challengeName) {
        return ResponseEntity.ok(gainAttributionService.getGainsAgents(challengeName));
    }

    @GetMapping("/salaries/{challengeName}")
    public ResponseEntity<List<GainSalarie>> getGainsSalaries(@PathVariable String challengeName) {
        return ResponseEntity.ok(gainAttributionService.getGainsSalaries(challengeName));
    }

    @GetMapping("/chefs-agence/{challengeName}")
    public ResponseEntity<List<GainChefAgence>> getGainsChefsAgence(@PathVariable String challengeName) {
        return ResponseEntity.ok(gainAttributionService.getGainsChefsAgence(challengeName));
    }

    @GetMapping("/chefs-region/{challengeName}")
    public ResponseEntity<List<GainChefRegion>> getGainsChefsRegion(@PathVariable String challengeName) {
        return ResponseEntity.ok(gainAttributionService.getGainsChefsRegion(challengeName));
    }



}

