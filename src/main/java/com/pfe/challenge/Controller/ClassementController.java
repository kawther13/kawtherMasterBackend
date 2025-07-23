package com.pfe.challenge.Controller;

import com.pfe.challenge.Service.ClassementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/classement")
@CrossOrigin(origins = "http://localhost:4200") // adapte si besoin
public class ClassementController {

    @Autowired
    private ClassementService classementService;

    /**
     * Génère et enregistre le classement pour un challenge donné.
     */
    @PostMapping("/{challengeName}")
    public ResponseEntity<String> genererClassement(@PathVariable String challengeName) {
        classementService.enregistrerClassement(challengeName);
        return ResponseEntity.ok("Classement généré avec succès pour le challenge : " + challengeName);
    }
}

