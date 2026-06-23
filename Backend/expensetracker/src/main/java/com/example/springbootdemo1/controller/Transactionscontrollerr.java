package com.example.springbootdemo1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootdemo1.model.Expense;
import com.example.springbootdemo1.model.Income;
import com.example.springbootdemo1.service.ExpenseService;
import com.example.springbootdemo1.service.IncomeService;

@RestController
@RequestMapping("/transactions")
@CrossOrigin(origins = "*")
public class Transactionscontrollerr {
	@Autowired
            private IncomeService incomeService;
	@Autowired
            private ExpenseService expenseservice;
	@GetMapping("/expenses/{userId}")
	  public List<Expense> getExpensesByUserId(@PathVariable Long userId) {
          return expenseservice.getExpensesByUserId(userId);
      }
	@GetMapping("/incomes/{userId}")
	  public List<Income> getIncomeByUserId(@PathVariable Long userId) {
	        return incomeService.getIncomeByUserId(userId);
	    }
}
