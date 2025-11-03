package com.example.demo.Entity;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Setter;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "bank_transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date dateTransaction;
    private Double montant;
    @Enumerated(EnumType.STRING)
    private TypeTransaction typeTransaction;
    @ManyToOne
    @JoinColumn(name = "compte_id")
    @JsonIgnore
    private Compte compte;
    
}
