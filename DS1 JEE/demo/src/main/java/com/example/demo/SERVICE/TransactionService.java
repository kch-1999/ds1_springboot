package com.example.demo.SERVICE;

import org.springframework.stereotype.Service;
import com.example.demo.Entity.*;
import com.example.demo.REPOSITORY.*;
import java.util.List;

@Service

public class TransactionService {
    private final TransactionR transactionR;
    private final CompteRepository compteRepository;

    public TransactionService(TransactionR transactionR, CompteRepository compteRepository) {
        this.transactionR = transactionR;
        this.compteRepository = compteRepository;
    }

    public Transaction getTransactionById(Long id) {
        return transactionR.findById(id).orElse(null);
    }

    public List<Transaction> getAllTransactions() {
        return transactionR.findAll();
    }

    public Transaction createTransaction(Transaction transaction) {
        return transactionR.save(transaction);
    }

    public void deleteTransaction(Long id) {
        transactionR.deleteById(id);
    }

    public Transaction updateTransaction(Long id, Transaction transaction) {
        Transaction transactionExisting = transactionR.findById(id).orElse(null);
        transactionExisting.setDateTransaction(transaction.getDateTransaction());
        transactionExisting.setMontant(transaction.getMontant());
        transactionExisting.setCompte(transaction.getCompte());
        return transactionR.save(transactionExisting);
    }

    public void effectuerTransaction(Long compteId, Double montant, String type) {
        Compte compte = compteRepository.findById(compteId).orElse(null);
        if (compte != null) {
            Transaction transaction = new Transaction();
            transaction.setCompte(compte);
            transaction.setMontant(montant);
            transaction.setDateTransaction(new java.util.Date());
            if (type.equals("Versement")) {
                compte.setSolde(compte.getSolde() + montant);
            } else if (type.equals("Retrait")) {
                compte.setSolde(compte.getSolde() - montant);
            }
            compteRepository.save(compte);
            transactionR.save(transaction);
        }
    }

}
