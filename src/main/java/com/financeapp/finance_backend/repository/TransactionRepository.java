package com.financeapp.finance_backend.repository;

import com.financeapp.finance_backend.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}