package com.example.banking.repository;

import com.example.banking.model.Account;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class AccountRepository {
    private final Map<Long, Account> accountMap = new HashMap<>();
    private long currentId = 1;

    public Account save(Account account) {
        if (account.getId() == null) account.setId(currentId++);
        accountMap.put(account.getId(), account);
        return account;
    }

    public Account findById(Long id) {
        return accountMap.get(id);
    }

    public List<Account> findAll() {
        return new ArrayList<>(accountMap.values());
    }
}
