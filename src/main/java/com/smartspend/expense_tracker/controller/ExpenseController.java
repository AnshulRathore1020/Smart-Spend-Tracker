package com.smartspend.expense_tracker.controller;

import com.smartspend.expense_tracker.entity.Expense;
import com.smartspend.expense_tracker.service.ExpenseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    
    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listExpenses", expenseService.getAllExpenses());
        return "index"; 
    }

   
    @GetMapping("/showNewExpenseForm")
    public String showNewExpenseForm(Model model) {
        Expense expense = new Expense();
        model.addAttribute("expense", expense);
        return "new_expense";
    }

    
    @PostMapping("/saveExpense")
    public String saveExpense(@ModelAttribute("expense") Expense expense, RedirectAttributes ra) {
        String message = expenseService.saveExpense(expense);
        if(message.contains("Warning")) {
            ra.addFlashAttribute("warn", message);
        }
        return "redirect:/";
    }
}