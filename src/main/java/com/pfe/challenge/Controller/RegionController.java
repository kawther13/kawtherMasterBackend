package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Region;
import com.pfe.challenge.Service.RegionService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/regions")
@CrossOrigin(origins = "http://localhost:4200")



public class RegionController {

    @Autowired
    private RegionService regionService;


    @PostMapping
    public Region saveRegion(@RequestBody Region region) {
        return regionService.saveRegion(region);
    }



    @GetMapping
    public List<Region> getAllRegions() {
        return regionService.getAllRegions();
    }

    @GetMapping("/{id}")

    public Region getRegionById(@PathVariable Long id) {
        return regionService.getRegionById(id);
    }

    @PutMapping("/{id}")
    public Region updateRegion(@PathVariable Long id, @RequestBody Region region) {
        return regionService.updateRegion(id, region);
    }

    @DeleteMapping("/{id}")
    public String deleteRegion(@PathVariable Long id) {
        regionService.deleteRegion(id);
        return "Région supprimée avec succès.";
    }
}

