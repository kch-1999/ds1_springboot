package com.example.demo.CONTROLLER;
import org.springframework.web.bind.annotation.*;
import com.example.demo.Entity.*;
import com.example.demo.SERVICE.*;
import java.util.List;
@RestController
@RequestMapping("/transactions")

public class TranasactionController {
    
    private final TransactionService transactionService;

    public TranasactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable Long id) {
        return transactionService.getTransactionById(id);
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return transactionService.createTransaction(transaction);
    }

    @DeleteMapping("/{id}")
    public void deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
    }

    @PutMapping("/{id}")
    public Transaction updateTransaction(@PathVariable Long id, @RequestBody Transaction transaction) {
        return transactionService.updateTransaction(id, transaction);
    }
    @PostMapping("/effectuer")
    public void effectuerTransaction(@RequestParam Long compteId, @RequestParam Double montant, @RequestParam String type) {
        transactionService.effectuerTransaction(compteId, montant, type);
    }
    
}
