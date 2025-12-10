package com.sec.jwt.controller;

import com.sec.jwt.model.Account;
import com.sec.jwt.model.Transaction;
import com.sec.jwt.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/create")
    public Account createAcc(@RequestParam String type) {
        return accountService.createAccount(type);
    }

    @GetMapping("/{accNo}/balance")
    public double getBalance(@PathVariable String accNo) {
        return accountService.getBalance(accNo);
    }

    @PostMapping("/{accNo}/deposit")
    public Transaction deposit(@PathVariable String accNo, @RequestParam double amount) {
        return accountService.deposit(accNo, amount);
    }

    @PostMapping("/{accNo}/withdraw")
    public Transaction withdraw(@PathVariable String accNo, @RequestParam double amount) {
        return accountService.withdraw(accNo, amount);
    }

    @PostMapping("/transfer")
    public Transaction transfer(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam double amount
    ) {
        return accountService.transfer(from, to, amount);
    }

    @GetMapping("/{accNo}/transactions")
    public List<Transaction> getTx(@PathVariable String accNo) {
        return accountService.getTransactions(accNo);
    }
    
    @GetMapping("/all")
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }
}

