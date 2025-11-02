package com.example.ExpenseTracker.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ExpenseTracker.Model.Expense;
import com.example.ExpenseTracker.Model.Income;
import com.example.ExpenseTracker.Service.ExpenseService;
import com.example.ExpenseTracker.Service.IncomeService;

@RestController
@CrossOrigin("*")
public class ExpenseController {

    @Autowired
    ExpenseService service;

    @PostMapping("/expense/add")
    public ResponseEntity<Map<String, String>> addExpense(@RequestBody Expense expense) {
        Map<String, String> response = new HashMap<>();
        try {
            service.entervalue(expense.getAmount(), expense.getCategory(), expense.getDate());
            response.put("message", "Expense added successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            response.put("error", "Error adding expense: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/api/expenses")
    public Iterable<Expense> getAllExpenses() {
        return service.getAllExpenses();
    }

    @PutMapping("/api/expense/update/{id}")
    public String updateExpense(@PathVariable int id, @RequestBody Expense expense) {
        try {
            service.updateExpense(id, expense);
            return "Expense updated successfully";
        } catch (Exception e) {
            return "Error updating expense: " + e.getMessage();
        }
    }

    // @GetMapping("/api/expense/sumofexpenses")
    // public double getSumOfExpenses() {
    //     return service.getSumOfExpenses();
    // }

    @DeleteMapping("/api/expense/delete/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable int id) {
        try {
            service.deleteExpense(id);
            return ResponseEntity.ok("Expense deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error deleting expense: " + e.getMessage());
        }
    }

    @Autowired
    IncomeService incomeService;

    @PostMapping("/api/income/add")
    public String addIncome(@RequestBody Income income) {
        try {
            incomeService.entervalue(income.getAmount(), income.getCategory(), income.getDate());
            return "Income added successfully";
        } catch (Exception e) {
            return "Error adding income: " + e.getMessage();
        }
    }

    @GetMapping("/api/income/view_all/")
    public Iterable<Income> getAllIncomes() {
        return incomeService.getAllIncomes();
    }

    @PutMapping("/api/income/update/{id}")
    public String updateIncome(@PathVariable int id, @RequestBody Income income) {
        try {
            incomeService.updateIncome(id, income);
            return "Income updated successfully";
        } catch (Exception e) {
            return "Error updating income: " + e.getMessage();
        }
    }

    @DeleteMapping("/api/income/delete/{id}")
    public String deleteIncome(@PathVariable int id) {
        try {
            incomeService.deleteIncome(id);
            return "Income deleted successfully";
        } catch (Exception e) {
            return "Error deleting income: " + e.getMessage();
        }
    }

    @GetMapping("/api/summary")
    public Map<String, Double> getSummary() {
        Map<String, Double> summary = new HashMap<>();
        summary.put("income", incomeService.getSumOfIncomes());
        summary.put("expense", service.getSumOfExpenses());
        summary.put("balance", incomeService.getSumOfIncomes() - service.getSumOfExpenses());
        return summary;
    }

    @GetMapping("/api/recent-transactions")
    public Iterable<Expense> getRecentExpenses() {
        return service.getRecentExpenses();
    }

    @GetMapping("/api/balance-history")
    public Iterable<Map<String, Double>> getBalanceHistory() {
        return service.getBalanceHistory();
    }
} 
