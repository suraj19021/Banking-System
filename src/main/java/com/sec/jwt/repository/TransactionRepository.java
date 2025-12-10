package com.sec.jwt.repository;

import com.sec.jwt.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

	List<Transaction> findByAccountNumber(String accountNumber);
}
