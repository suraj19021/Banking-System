package com.sec.jwt.service.impl;

import com.sec.jwt.model.Account;
import com.sec.jwt.model.Transaction;
import com.sec.jwt.repository.AccountRepository;
import com.sec.jwt.repository.TransactionRepository;
import com.sec.jwt.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public Account createAccount(String accountType) {

        String accNo = "ACC" + System.currentTimeMillis();

        Account account = Account.builder()
                .accountNumber(accNo)
                .accountType(accountType)
                .balance(0)
                .createdAt(LocalDateTime.now())
                .build();

        return accountRepository.save(account);
    }

    @Override
    public double getBalance(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        return account.getBalance();
    }

    public Transaction deposit(String accountNumber, double amount) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .accountNumber(accountNumber)
                .type("DEPOSIT")
                .amount(amount)
                .details("Deposit successful")
                .createdAt(LocalDateTime.now())
                .build();

        return transactionRepository.save(transaction);
    }

    public Transaction withdraw(String accountNumber, double amount) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);

        Transaction tx = Transaction.builder()
                .accountNumber(accountNumber)
                .amount(amount)
                .type("WITHDRAW")
                .details("Withdraw successful")
                .createdAt(LocalDateTime.now())
                .build();

        return transactionRepository.save(tx);
    }

    public Transaction transfer(String fromAcc, String toAcc, double amount) {

        withdraw(fromAcc, amount);
        deposit(toAcc, amount);

        Transaction tx = Transaction.builder()
                .accountNumber(fromAcc)
                .amount(amount)
                .type("TRANSFER")
                .details("Transferred to " + toAcc)
                .createdAt(LocalDateTime.now())
                .build();

        return transactionRepository.save(tx);
    }

    public List<Transaction> getTransactions(String accountNumber) {
        return transactionRepository.findByAccountNumber(accountNumber);
    }
    
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

}
