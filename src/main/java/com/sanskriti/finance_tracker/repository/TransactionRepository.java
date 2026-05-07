package com.sanskriti.finance_tracker.repository;
import com.sanskriti.finance_tracker.entity.Transaction;
import org.springframework.data.repository.CrudRepository;
import java.util.List;
public interface TransactionRepository extends CrudRepository<Transaction,Long>{
    List<Transaction>findByType(Transaction.Type type);
    List<Transaction>findByCategory(String category);


}
