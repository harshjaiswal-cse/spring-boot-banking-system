package com.example.banking.service;

import com.example.banking.model.Account;
import com.example.banking.repository.AccountRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountService {
    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public Account createAccount(Long customerId, String type, Double initialBalance) {
        Account account = Account.builder()
                .customerId(customerId)
                .type(type)
                .balance(initialBalance)
                .build();
        return repository.save(account);
    }

    public Account getAccount(Long accountId) {
        Account account = repository.findById(accountId);
        if (account == null) throw new RuntimeException("Account not found");
        return account;
    }

    public Double getBalance(Long accountId) {
        return getAccount(accountId).getBalance();
    }

    public List<Account> getAllAccounts() {
        return repository.findAll();
    }
}
