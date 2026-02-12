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
	
	public String saveExpense(Expense expense) {
		expenseRepository.save(expense);
		
		if(expense.getAmount()>10000) {
			return "Warning: High spending detected!";
		}
		
		return "Success";
	}
	
	
}
