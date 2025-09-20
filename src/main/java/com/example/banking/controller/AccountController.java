package com.example.banking.controller;

import com.example.banking.model.Account;
import com.example.banking.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final AccountService service;

    public AccountController(AccountService service) { this.service = service; }

    @PostMapping("/create")
    public Account createAccount(@RequestParam Long customerId,
                                 @RequestParam String type,
                                 @RequestParam Double balance) {
        return service.createAccount(customerId, type, balance);
    }

    @GetMapping("/{id}/balance")
    public Double getBalance(@PathVariable Long id) { return service.getBalance(id); }
}
