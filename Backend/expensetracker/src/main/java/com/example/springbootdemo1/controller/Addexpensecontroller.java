package com.example.springbootdemo1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootdemo1.model.Expense;
import com.example.springbootdemo1.service.ExpenseService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/expenses")
public class Addexpensecontroller {
	        @Autowired
                private ExpenseService expenseService;
	        
	        @PostMapping("/addExpense")
	        public Expense addExpense(@RequestBody Expense expense) {
		    	   return expenseService.addExpense(expense);
		       }
                @GetMapping("/getAllExpense")
	        public List<Expense> getallExpense() {
		    	   return expenseService.getallExpense();
		       }
                @GetMapping("/getExpenseById/{id}")
                public Expense getExpenseById(@PathVariable Long id) {
     	    	   return expenseService.getExpenseById(id);
     	       }
                @PutMapping("/updateById/{id}")
                public Expense updateExpenseById(@PathVariable Long id, @RequestBody Expense updatedExpense) {
     	    	  return expenseService.updateExpenseById(id,updatedExpense);
                }
                @DeleteMapping("/delete/{id}")
                public void deleteExpense(@PathVariable Long id) {
    	    	     expenseService.deleteExpense(id);
    	       }
}
