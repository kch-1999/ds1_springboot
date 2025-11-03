package com.example.demo.SERVICE;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.demo.Entity.*;
import com.example.demo.REPOSITORY.*;
@Service


public class CompteService {
    private final CompteRepository compteRepository;
    private final UserReposirory userRepository;

    public CompteService(CompteRepository compteRepository , UserReposirory userRepository) {
        this.compteRepository = compteRepository;
        this.userRepository = userRepository;
    }

    public Compte getCompteById(Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    public List<Compte> getAllComptes() {
        return compteRepository.findAll();
    }
   public Compte createCompte(Long userId, Compte compte) {
    User user = userRepository.findById(userId)
        .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

    compte.setUser(user);
    return compteRepository.save(compte);
}
    public void deleteCompte(Long id) {
        compteRepository.deleteById(id);
    }
    public Compte updateCompte(Long id, Compte compte) {
          Compte compteexisting = compteRepository.findById(id).orElse(null);
        compteexisting.setNumero(compte.getNumero());
        compteexisting.setSolde(compte.getSolde());

        return compteRepository.save(compteexisting);
       
    }
    
}
