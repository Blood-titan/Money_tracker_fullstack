package com.example.ExpenseTracker.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.ExpenseTracker.Model.Income;

@Repository
public interface IncomeRepository extends  JpaRepository<Income, Integer> {
    @Query("SELECT SUM(i.amount) FROM Income i")
    Double sumOfIncomes();
}
