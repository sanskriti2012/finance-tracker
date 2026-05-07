package com.sanskriti.finance_tracker.controller;
import com.sanskriti.finance_tracker.entity.Transaction;
import com.sanskriti.finance_tracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    @Autowired
    private TransactionRepository repository;
    
    @GetMapping
    public List<Transaction> getAll(){
        return (List<Transaction>) repository.findAll();
    }
    
    @PostMapping
    public Transaction add(@RequestBody Transaction transaction){
        System.out.println("Received transaction: " + transaction);
        System.out.println("Description: " + transaction.getDescription());
        System.out.println("Amount: " + transaction.getAmount());
        System.out.println("Type: " + transaction.getType());
        System.out.println("Category: " + transaction.getCategory());
        return repository.save(transaction);
    }
    
    @GetMapping("/income")
    public List<Transaction> getIncome(){
        return repository.findByType(Transaction.Type.INCOME);
    }
}
