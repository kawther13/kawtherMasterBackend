package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Concerner;
import com.pfe.challenge.Service.ConcernerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/concerners")
@CrossOrigin(origins = "http://localhost:4200")
public class ConcernerController {

    @Autowired
    private ConcernerService concernerService;

    @PostMapping
    public Concerner save(@RequestBody Concerner concerner) {
        return concernerService.saveConcerner(concerner);
    }

    @GetMapping
    public List<Concerner> getAll() {
        return concernerService.getAllConcerners();
    }

    @GetMapping("/{id}")
    public Concerner getById(@PathVariable Long id) {
        return concernerService.getConcernerById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        concernerService.deleteConcerner(id);
    }
}