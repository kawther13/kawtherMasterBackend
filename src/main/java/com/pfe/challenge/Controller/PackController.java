package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Pack;
import com.pfe.challenge.Repository.PackRepository;
import com.pfe.challenge.Service.PackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/packs")
@CrossOrigin(origins = "http://localhost:4200")
public class PackController {

    @Autowired
    private PackRepository packRepository;

    @PostMapping("/save")
    public Pack createPack(@RequestBody Pack pack) {
        if (packRepository.existsByName(pack.getName())) {
            throw new RuntimeException("Pack name already exists");
        }
        return packRepository.save(pack);
    }

    @GetMapping("/{id}")
    public Pack getPack(@PathVariable Long id) {
        return packRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pack not found with id " + id));
    }

    @GetMapping("/all")
    public List<Pack> getAllPacks() {
        return packRepository.findAll();
    }

    @DeleteMapping("/delete/{id}")
    public String deletePack(@PathVariable Long id) {
        if (!packRepository.existsById(id)) {
            throw new RuntimeException("Pack not found with id " + id);
        }
        packRepository.deleteById(id);
        return "Pack with id " + id + " has been deleted.";
    }
}
