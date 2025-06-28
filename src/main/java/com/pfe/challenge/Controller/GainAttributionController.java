package com.pfe.challenge.Controller;

import com.pfe.challenge.Service.implimentation.GainAttributionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
        gainAttributionService.executerGainPourChallenge(id);
        return ResponseEntity.ok("✅ Attribution des gains exécutée pour le Challenge ID : " + id);
    }

}

