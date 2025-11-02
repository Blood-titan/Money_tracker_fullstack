package com.example.ExpenseTracker.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ExpenseTracker.Model.Income;
import com.example.ExpenseTracker.Repository.IncomeRepository;

@Service
public class IncomeService {
    @Autowired
    IncomeRepository incomeRepository;

    public void entervalue(double amount, String category, String date) {
        Income income = new Income(amount, category, date);
        incomeRepository.save(income);


    }

    public Iterable<Income> getAllIncomes() {
        return incomeRepository.findAll();
    }

    public void updateIncome(int id, Income income) {
        Income existingIncome = incomeRepository.findById(id).orElseThrow(() -> new RuntimeException("Income not found with id: " + id));
        if (existingIncome != null) {
            existingIncome.setAmount(income.getAmount());
            existingIncome.setCategory(income.getCategory());
            existingIncome.setDate(income.getDate());
            incomeRepository.save(existingIncome);
        }
    }

    public void deleteIncome(int id) {
    if (incomeRepository.existsById(id)) {
        incomeRepository.deleteById(id);
    } else {
        throw new RuntimeException("Income with ID " + id + " does not exist.");
    }
}

    public Double getSumOfIncomes() {
        return incomeRepository.sumOfIncomes();
    }
    
        
}
