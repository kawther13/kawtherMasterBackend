package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.*;
import com.pfe.challenge.Repository.ChallengeRepository;
import com.pfe.challenge.Repository.ConcernerRepository;
import com.pfe.challenge.Service.ChallengeService;
import com.pfe.challenge.Service.ConcernerService;
import com.pfe.challenge.Service.implimentation.NotificationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
@RestController
@RequestMapping("/challenges")
@CrossOrigin(origins = "http://localhost:4200")
public class ChallengeController {

    @Autowired
    private ChallengeService challengeService;
    @Autowired
    private ConcernerService concernerService;
    @Autowired
    private ChallengeRepository challengeRepository;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private ConcernerRepository concernerRepository;

    @PostMapping
    public Challenge saveChallenge(@RequestBody Challenge challenge) {
       /**List<Concerner> attachedConcerners = challenge.getConcerners().stream()
                .map(c -> concernerRepository.findById(c.getId()).orElseThrow())
                .collect(Collectors.toList());
        challenge.setConcerners(attachedConcerners);**/
       /** Challenge saved = challengeRepository.save(challenge);*/
        Challenge saved =challengeService.saveChallenge(challenge);
        /** notificationService.notifyUsersOfNewChallenge(saved);*/
        return saved;
    }



    @GetMapping
    public Page<Challenge> getAllChallenges(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return challengeService.getAllChallenges(pageable);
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



    @PostMapping("/test-mail")
    public String testMail() {
        notificationService.envoyerMail(
                "kawtharammar883@gmail.com",
                "verification",
                "✅ Ceci est un mail de test envoyé depuis ton projet Spring Boot."
        );
        return "✅ Mail de test envoyé (si la configuration est correcte).";
    }

/****** les concer par le challenge
 */
@GetMapping("/by-challenge/{challengeId}")
public ResponseEntity<List<Concerner>> getConcernersByChallenge(@PathVariable Long challengeId) {
    List<Concerner> concerners = concernerService.getConcernersByChallengeId(challengeId);
    return ResponseEntity.ok(concerners);
}
}
