package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.PalierClassement;
import com.pfe.challenge.Service.PalierClassementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping("/palierClassements")
@CrossOrigin(origins = "http://localhost:4200")


@RestController

public class PalierClassementController {

    @Autowired
    private PalierClassementService palierClassementService;


    @PostMapping("/{rolePalierId}")
    public ResponseEntity<PalierClassement> create(@PathVariable Long rolePalierId, @RequestBody PalierClassement pc) {
        return ResponseEntity.ok(palierClassementService.create(rolePalierId, pc));
    }

    @GetMapping("/byRolePalier/{rolePalierId}")
    public ResponseEntity<List<PalierClassement>> getByRolePalier(@PathVariable Long rolePalierId) {
        return ResponseEntity.ok(palierClassementService.getByRolePalier(rolePalierId));
    }



    @PutMapping("/{id}")
    public ResponseEntity<PalierClassement> update(@PathVariable Long id, @RequestBody PalierClassement pc) {
        return ResponseEntity.ok(palierClassementService.update(id, pc));
    }






    // Supprimer par ID

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        palierClassementService.delete(id);
        return ResponseEntity.ok().build();



}}
