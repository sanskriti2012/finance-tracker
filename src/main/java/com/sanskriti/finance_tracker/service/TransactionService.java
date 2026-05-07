package com.sanskriti.finance_tracker.service;
import com.sanskriti.finance_tracker.entity.Transaction;
import com.sanskriti.finance_tracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepository repository;
    public Iterable<Transaction> getAllTransaction(){
        return repository.findAll();
    }
    public Transaction saveTransaction(Transaction transaction){
        return repository.save(transaction);
    }

}
