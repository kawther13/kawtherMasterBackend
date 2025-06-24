package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.PalierCommission;
import com.pfe.challenge.Service.PalierCommissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/commissions")
@CrossOrigin(origins = "http://localhost:4200")
public class PalierCommissionController {
    @Autowired
    private PalierCommissionService commissionService;

    @PostMapping("/{rolePalierId}")
    public ResponseEntity<PalierCommission> create(@PathVariable Long rolePalierId, @RequestBody PalierCommission commission) {
        return ResponseEntity.ok(commissionService.create(rolePalierId, commission));
    }

    @GetMapping("/byRolePalier/{rolePalierId}")
    public ResponseEntity<List<PalierCommission>> getByRolePalier(@PathVariable Long rolePalierId) {
        return ResponseEntity.ok(commissionService.getByRolePalier(rolePalierId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PalierCommission> getById(@PathVariable Long id) {
        return ResponseEntity.ok(commissionService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PalierCommission> update(@PathVariable Long id, @RequestBody PalierCommission commission) {
        return ResponseEntity.ok(commissionService.update(id, commission));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        commissionService.delete(id);
        return ResponseEntity.ok().build();
    }
}
