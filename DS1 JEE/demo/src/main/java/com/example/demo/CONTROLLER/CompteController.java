package com.example.demo.CONTROLLER;
import org.springframework.web.bind.annotation.*;
import com.example.demo.Entity.*;
import com.example.demo.SERVICE.*;
import java.util.List;
@RestController
@RequestMapping("/comptes")

public class CompteController {
    
    private final CompteService compteService;

    public CompteController(CompteService compteService) {
        this.compteService = compteService;
    }

    @GetMapping("/{id}")
    public Compte getCompteById(@PathVariable Long id) {
        return compteService.getCompteById(id);
    }

    @GetMapping
    public List<Compte> getAllComptes() {
        return compteService.getAllComptes();
    }

    @PostMapping("/user/{userId}")
    public Compte createCompte(@PathVariable Long userId, @RequestBody Compte compte) {
        return compteService.createCompte(userId, compte);
    }


    @DeleteMapping("/{id}")
    public void deleteCompte(@PathVariable Long id) {
        compteService.deleteCompte(id);
    }

    @PutMapping("/{id}")
    public Compte updateCompte(@PathVariable Long id, @RequestBody Compte compte) {
        return compteService.updateCompte(id, compte);
    }
}
