package com.pfe.challenge.Controller;

import com.pfe.challenge.Service.implimentation.TransactionVerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/verification")
public class TransactionVerificationController {

    @Autowired
    private TransactionVerificationService service;

    @PostMapping("/verify/{challengeId}")
    public ResponseEntity<String> verify(@PathVariable Long challengeId) {
        service.verifyTransactionsForChallenge(challengeId);
        return ResponseEntity.ok("Vérification et enregistrement terminés !");
    }
}

