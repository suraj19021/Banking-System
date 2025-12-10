package com.sec.jwt.service.impl;

import com.sec.jwt.model.Transaction;
import com.sec.jwt.repository.TransactionRepository;
import com.sec.jwt.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    @Override
    public Transaction record(String accountNumber, double amount, String type, String details) {
        Transaction transaction = Transaction.builder()
                .accountNumber(accountNumber)
                .type(type)
                .amount(amount)
                .details(details)
                .createdAt(LocalDateTime.now())
                .build();

        return transactionRepository.save(transaction);
    }
    
    @Override
    public Transaction getById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

}
