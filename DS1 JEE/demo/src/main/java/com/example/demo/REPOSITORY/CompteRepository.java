package com.example.demo.REPOSITORY;
import com.example.demo.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository

public interface CompteRepository extends JpaRepository<Compte, Long> {
    
    
}
