package com.example.demo.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name = " bank_compte")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numero;
    @Enumerated(EnumType.STRING)
    private typecompte typeCompte;
    private Double solde;
    private Date dateCreation;
    @ManyToOne
@JoinColumn(name = "user_id")
@JsonIgnore
private User user;

 @OneToMany(mappedBy = "compte", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Transaction> transactions;




}
