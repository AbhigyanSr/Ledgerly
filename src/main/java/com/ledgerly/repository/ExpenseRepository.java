package com.ledgerly.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ledgerly.model.Expense;

public interface ExpenseRepository extends JpaRepository <Expense, Long> {
}
