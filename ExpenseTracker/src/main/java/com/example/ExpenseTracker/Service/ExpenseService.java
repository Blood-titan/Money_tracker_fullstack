package com.example.ExpenseTracker.Service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ExpenseTracker.Model.Expense;
import com.example.ExpenseTracker.Repository.ExpenseRepository;

@Service
public class ExpenseService {
    @Autowired
    ExpenseRepository expenseRepository;

    public void entervalue(double amount, String category, String date) {
        Expense expense = new Expense(amount, category, date);
        expenseRepository.save(expense);


    }

    public Iterable<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    public void updateExpense(int id, Expense expense) {
        Expense existingExpense = expenseRepository.findById(id).orElse(null);
        if (existingExpense != null) {
            existingExpense.setAmount(expense.getAmount());
            existingExpense.setCategory(expense.getCategory());
            existingExpense.setDate(expense.getDate());
            expenseRepository.save(existingExpense);
        }
    }

    public double getSumOfExpenses() {
        return expenseRepository.getTotalExpenses();
    }

    public void deleteExpense(int id) {
        expenseRepository.deleteById(id);
    }

    public Iterable<Expense> getRecentExpenses() {
        return expenseRepository.findRecentExpenses();
    }

    public Iterable<Map<String, Double>> getBalanceHistory() 
    {
        return expenseRepository.getBalanceHistory();
    }

    public void deleteById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    
}
    

