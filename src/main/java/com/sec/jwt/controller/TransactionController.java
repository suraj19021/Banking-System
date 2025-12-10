package com.sec.jwt.controller;

import com.sec.jwt.model.Transaction;
import com.sec.jwt.service.TransactionService;
import com.sec.jwt.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final AccountService accountService;
    private final TransactionService transactionService; 


    // Record a transaction: DEPOSIT, WITHDRAW, TRANSFER
    @PostMapping("/record")
    public ResponseEntity<Transaction> recordTransaction(
            @RequestParam String accountNumber,
            @RequestParam double amount,
            @RequestParam String type,
            @RequestParam(required = false, defaultValue = "") String details,
            @RequestParam(required = false) String toAccount
    ) {

        Transaction transaction;

        switch (type.toUpperCase()) {
            case "DEPOSIT":
                transaction = accountService.deposit(accountNumber, amount);
                break;
            case "WITHDRAW":
                transaction = accountService.withdraw(accountNumber, amount);
                break;
            case "TRANSFER":
                if (toAccount == null || toAccount.isEmpty()) {
                    throw new IllegalArgumentException("toAccount is required for TRANSFER");
                }
                transaction = accountService.transfer(accountNumber, toAccount, amount);
                break;
            default:
                throw new IllegalArgumentException("Invalid transaction type.");
        }

        if (!details.isEmpty()) {
            transaction.setDetails(details);
        }

        return ResponseEntity.ok(transaction);
    }

    // Get account balance
    @GetMapping("/balance")
    public ResponseEntity<Double> getBalance(@RequestParam String accountNumber) {
        return ResponseEntity.ok(accountService.getBalance(accountNumber));
    }

    // Get all transactions for an account
    @GetMapping("/history")
    public ResponseEntity<List<Transaction>> getTransactions(@RequestParam String accountNumber) {
        return ResponseEntity.ok(accountService.getTransactions(accountNumber));
    }

    // Get single transaction by ID
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
        Transaction tx = transactionService.getById(id);
        return ResponseEntity.ok(tx);
    }
}
