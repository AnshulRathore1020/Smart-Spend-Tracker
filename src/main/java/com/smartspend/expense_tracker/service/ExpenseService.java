package com.smartspend.expense_tracker.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartspend.expense_tracker.entity.Expense;
import com.smartspend.expense_tracker.repository.ExpenseRepository;

@Service
public class ExpenseService {
	
	@Autowired
	private ExpenseRepository expenseRepository;
	
	public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }
	
	public void saveExpense(Expense expense) {
		expenseRepository.save(expense);
	}
	
	
}
