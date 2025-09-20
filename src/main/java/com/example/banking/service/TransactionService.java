package com.example.banking.service;

import com.example.banking.model.Account;
import com.example.banking.model.Transaction;
import com.example.banking.repository.AccountRepository;
import com.example.banking.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionService(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    private Account getAccountOrThrow(Long accountId) {
        Account account = accountRepository.findById(accountId);
        if (account == null) throw new RuntimeException("Account not found");
        return account;
    }

    public Transaction deposit(Long accountId, Double amount) {
        Account account = getAccountOrThrow(accountId);
        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);

        Transaction txn = Transaction.builder()
                .accountId(accountId)
                .type("deposit")
                .amount(amount)
                .date(LocalDateTime.now())
                .build();

        return transactionRepository.save(txn);
    }

    public Transaction withdraw(Long accountId, Double amount) {
        Account account = getAccountOrThrow(accountId);
        if (account.getBalance() < amount) throw new RuntimeException("Insufficient balance");
        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);

        Transaction txn = Transaction.builder()
                .accountId(accountId)
                .type("withdraw")
                .amount(amount)
                .date(LocalDateTime.now())
                .build();

        return transactionRepository.save(txn);
    }

    public Transaction transfer(Long fromAccountId, Long toAccountId, Double amount) {
        Account from = getAccountOrThrow(fromAccountId);
        Account to = getAccountOrThrow(toAccountId);

        if (from.getBalance() < amount) throw new RuntimeException("Insufficient balance");
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        accountRepository.save(from);
        accountRepository.save(to);

        Transaction txn = Transaction.builder()
                .accountId(fromAccountId)
                .type("transfer")
                .amount(amount)
                .date(LocalDateTime.now())
                .build();

        return transactionRepository.save(txn);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
