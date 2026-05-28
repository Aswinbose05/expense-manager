package com.expense.ExpenseManager.repository;

import com.expense.ExpenseManager.model.Expense;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

}