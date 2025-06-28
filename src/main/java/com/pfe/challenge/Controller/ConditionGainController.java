package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.ConditionGain;
import com.pfe.challenge.Service.ConditionGainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/conditionGains")

@CrossOrigin(origins = "http://localhost:4200")
public class ConditionGainController {

    @Autowired
    private ConditionGainService conditionGainService;


    @PostMapping("/{challengeId}")
    public ConditionGain addConditionGain(@PathVariable Long challengeId, @RequestBody ConditionGain conditionGain) {
        return conditionGainService.addConditionGain(challengeId, conditionGain);
    }

    @PutMapping("/{id}")
    public ConditionGain updateConditionGain(@PathVariable Long id, @RequestBody ConditionGain conditionGain) {
        return conditionGainService.updateConditionGain(id, conditionGain);
    }

    @DeleteMapping("/{id}")
    public void deleteConditionGain(@PathVariable Long id) {
        conditionGainService.deleteConditionGain(id);
    }

    @GetMapping("/byChallenge/{challengeId}")
    public List<ConditionGain> getConditionGainsByChallenge(@PathVariable Long challengeId) {
        return conditionGainService.getConditionGainsByChallenge(challengeId);
    }
}

    // Get all

