package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Service.DashbordParticipantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/partic")
@CrossOrigin(origins = "http://localhost:4200")

public class DashbordParticipantController {

    @Autowired
    private DashbordParticipantService dashbordParticipantService;
    @GetMapping("/participant/{codePar}/stats")
    public Map<String, Long> getStatsByEtat(@PathVariable String codePar) {
        return dashbordParticipantService.getStatsByCodePar(codePar);
    }

    @GetMapping("/participant/{codePar}/challenges-en-attente")
    public List<Challenge> getChallengesEnAttente(@PathVariable String codePar) {
        return dashbordParticipantService.getChallengesEnAttente(codePar);
    }



    @GetMapping("/participant/{codePar}/challenges-acceptees")
    public List<Challenge> getChallengesAcceptees(@PathVariable String codePar) {
        return dashbordParticipantService.getChallengesAcceptees(codePar);
    }
    @GetMapping("/participant/{codePar}/products")
    public List<Map<String, Object>> getProductsByParticipant(@PathVariable String codePar) {
        return dashbordParticipantService.getProductsByParticipant(codePar);
    }

    @GetMapping("/stats/{codePar}")
    public Map<String, Object> getStats(@PathVariable String codePar) {
        return dashbordParticipantService.getStatsByParticipant(codePar);
    }


    @GetMapping("/revenu-semaine/{codePar}")
    public List<Map<String, Object>> getRevenuParSemaine(@PathVariable String codePar) {
        return dashbordParticipantService.getRevenuParProduitParSemaine(codePar);
    }

    @GetMapping("/challenges")
    public List<Challenge> getChallengesByStatus(
            @RequestParam String codePar,
            @RequestParam String status) {
        // status = ACCEPTE / REFUSE / EN_ATTENTE
        return dashbordParticipantService.getChallengesByParticipantAndEtat(codePar, status);
    }
}
