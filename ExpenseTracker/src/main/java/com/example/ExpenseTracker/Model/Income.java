package com.example.ExpenseTracker.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
public class Income {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int  id;
    private double amount;
    private String category;
    private String date;
    public Income(double amount, String category, String date) {
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

}
