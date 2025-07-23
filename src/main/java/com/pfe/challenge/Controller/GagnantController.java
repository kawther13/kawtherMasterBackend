package com.pfe.challenge.Controller;

import com.pfe.challenge.Service.implimentation.GagnantService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gagnants")
@RequiredArgsConstructor
public class GagnantController {

@Autowired
        private GagnantService gagnantService;

    @PostMapping("/enregistrer/{challengeName}")
    public ResponseEntity<String> enregistrerGagnants(@PathVariable String challengeName) {
        try {
            gagnantService.enregistrerGagnants(challengeName);
            return ResponseEntity.ok("🎉 Gagnants enregistrés avec succès pour le challenge : " + challengeName);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("❌ Erreur lors de l’enregistrement des gagnants : " + e.getMessage());
        }
    }


}
