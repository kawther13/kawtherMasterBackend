package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.TypeScore;
import com.pfe.challenge.Service.TypeScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/type-scores")
@CrossOrigin(origins = "http://localhost:4200")
public class TypeScoreController {

    @Autowired
    private TypeScoreService typeScoreService;

    @GetMapping
    public List<TypeScore> getAll() {
        return typeScoreService.getAll();
    }

    @PostMapping
    public TypeScore create(@RequestBody TypeScore typeScore) {
        return typeScoreService.save(typeScore);
    }

    @GetMapping("/{id}")
    public TypeScore getById(@PathVariable Long id) {
        return typeScoreService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        typeScoreService.delete(id);
    }
}
