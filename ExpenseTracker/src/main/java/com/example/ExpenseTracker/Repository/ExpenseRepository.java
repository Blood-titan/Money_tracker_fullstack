package com.example.ExpenseTracker.Repository;

import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.ExpenseTracker.Model.Expense;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Integer> {
    @Query("SELECT SUM(e.amount) FROM Expense e")
    Double getTotalExpenses();

    @Query(value = """
    SELECT 
        id,
        category,
        date,
        CONCAT('+', amount) AS amount
    FROM income

    UNION ALL

    SELECT 
        id,
        category,
        date,
        CONCAT('-', amount) AS amount
    FROM expense

    ORDER BY date DESC
    LIMIT 7
""", nativeQuery = true)

    Iterable<Expense> findRecentExpenses();

    
    @Query(value = """
    SELECT 
  txn_date,
  SUM(amount) AS net_amount
FROM (
  SELECT 
    date::date AS txn_date,
    amount
  FROM income
  WHERE date::date >= CURRENT_DATE - INTERVAL '5 days'

  UNION ALL

  SELECT 
    date::date AS txn_date,
    amount  
  FROM expense
  WHERE date::date >= CURRENT_DATE - INTERVAL '5 days'
) AS combined
GROUP BY txn_date
ORDER BY txn_date;

    """, nativeQuery = true)
    Iterable<Map<String, Double>> getBalanceHistory();

}
