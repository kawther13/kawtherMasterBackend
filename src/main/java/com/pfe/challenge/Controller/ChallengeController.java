package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Challenge;
import com.pfe.challenge.Model.Concerner;
import com.pfe.challenge.Repository.ChallengeRepository;
import com.pfe.challenge.Repository.ConcernerRepository;
import com.pfe.challenge.Service.ChallengeService;
import com.pfe.challenge.Service.implimentation.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/challenges")
@CrossOrigin(origins = "http://localhost:4200")
public class ChallengeController {

    @Autowired
    private ChallengeService challengeService;
    @Autowired
    private ChallengeRepository challengeRepository;
    @Autowired
    private NotificationService notificationService;
    @Autowired
    private ConcernerRepository concernerRepository;
    @PostMapping
    public Challenge saveChallenge(@RequestBody Challenge challenge) {
        // Remettre les Concerners existants pour être sûr qu'ils sont gérés correctement
        List<Concerner> attachedConcerners = challenge.getConcerners().stream()
                .map(c -> concernerRepository.findById(c.getId()).orElseThrow())
                .collect(Collectors.toList());

        challenge.setConcerners(attachedConcerners);

        Challenge saved = challengeRepository.save(challenge);

        notificationService.notifyUsersOfNewChallenge(saved);

        return saved;
    }


    @GetMapping
    public List<Challenge> getAllChallenges() {
        return challengeService.getAllChallenges();
    }

    @GetMapping("/{id}")
    public Challenge getChallengeById(@PathVariable Long id) {
        return challengeService.getChallengeById(id)
                .orElseThrow(() -> new RuntimeException("Challenge not found with id " + id));
    }

    @PutMapping("/{id}")
    public Challenge updateChallenge(@PathVariable Long id, @RequestBody Challenge challenge) {
        return challengeService.updateChallenge(id, challenge);
    }

    @DeleteMapping("/{id}")
    public void deleteChallenge(@PathVariable Long id) {
        challengeService.deleteChallenge(id);
    }






    /******* testtt mail*****/
    @PostMapping("/test-mail")
    public String testMail() {
        notificationService.envoyerMail(
                "kawtharammar883@gmail.com",  // 💡 Mets ici un destinataire réel, par ex ton propre email ou un autre
                "verification",
                "✅ Ceci est un mail de test envoyé depuis ton projet Spring Boot."
        );
        return "✅ Mail de test envoyé (si la configuration est correcte).";
    }
}
