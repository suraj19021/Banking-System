package com.sec.jwt.service;

import com.sec.jwt.model.Account;
import com.sec.jwt.model.Transaction;

import java.util.List;

public interface AccountService {

    Account createAccount(String accountType);

    double getBalance(String accountNumber);

    Transaction deposit(String accountNumber, double amount);

    Transaction withdraw(String accountNumber, double amount);

    Transaction transfer(String fromAcc, String toAcc, double amount);

    List<Transaction> getTransactions(String accountNumber);
    
    List<Account> getAllAccounts();

}
