package com.expense.ExpenseManager.service;

import com.expense.ExpenseManager.model.Expense;
import com.expense.ExpenseManager.repository.ExpenseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository repository;

    // Get All Expenses
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // Add Expense
    public Expense addExpense(Expense expense) {
        return repository.save(expense);
    }

    // Update Expense
    public Expense updateExpense(Long id, Expense updatedExpense) {

        Expense expense = repository.findById(id).orElseThrow();

        expense.setTitle(updatedExpense.getTitle());
        expense.setAmount(updatedExpense.getAmount());
        expense.setCategory(updatedExpense.getCategory());
        expense.setDate(updatedExpense.getDate());
        expense.setDescription(updatedExpense.getDescription());

        return repository.save(expense);
    }

    // Delete Expense
    public void deleteExpense(Long id) {
        repository.deleteById(id);
    }
}