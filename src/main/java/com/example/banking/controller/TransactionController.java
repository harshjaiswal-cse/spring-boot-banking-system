package com.example.banking.controller;

import com.example.banking.model.Transaction;
import com.example.banking.service.TransactionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionService service;

    public TransactionController(TransactionService service) { this.service = service; }

    @PostMapping("/deposit")
    public Transaction deposit(@RequestParam Long accountId, @RequestParam Double amount) {
        return service.deposit(accountId, amount);
    }

    @PostMapping("/withdraw")
    public Transaction withdraw(@RequestParam Long accountId, @RequestParam Double amount) {
        return service.withdraw(accountId, amount);
    }

    @PostMapping("/transfer")
    public Transaction transfer(@RequestParam Long fromAccountId,
                                @RequestParam Long toAccountId,
                                @RequestParam Double amount) {
        return service.transfer(fromAccountId, toAccountId, amount);
    }

    @GetMapping
    public List<Transaction> getAllTransactions() { return service.getAllTransactions(); }
}
