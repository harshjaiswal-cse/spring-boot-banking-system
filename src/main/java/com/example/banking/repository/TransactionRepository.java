package com.example.banking.repository;

import com.example.banking.model.Transaction;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TransactionRepository {
    private final Map<Long, Transaction> transactionMap = new HashMap<>();
    private long currentId = 1;

    public Transaction save(Transaction transaction) {
        if (transaction.getId() == null) transaction.setId(currentId++);
        transactionMap.put(transaction.getId(), transaction);
        return transaction;
    }

    public Transaction findById(Long id) {
        return transactionMap.get(id);
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(transactionMap.values());
    }
}
