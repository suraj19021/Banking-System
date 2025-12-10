package com.sec.jwt.service;

import com.sec.jwt.model.Transaction;


public interface TransactionService {
    Transaction record(String accountNumber, double amount, String type, String details);
    Transaction getById(Long id);

}
