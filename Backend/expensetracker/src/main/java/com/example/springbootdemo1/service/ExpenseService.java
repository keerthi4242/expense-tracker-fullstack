package com.example.springbootdemo1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.springbootdemo1.model.Expense;
import com.example.springbootdemo1.repository.ExpenseRepository;

@Service
public class ExpenseService {
	      @Autowired
	     private  ExpenseRepository expenserepository;
	      
	       public Expense addExpense(Expense expense) {
	    	   return expenserepository.save(expense);
	       }
	     
	      public List<Expense> getallExpense() {
	    	   return expenserepository.findAll();
	       }
	      
	     
	      public Expense getExpenseById(Long id) {
	    	   return expenserepository.findById(id).orElse(null);
	       }
	      
	      public Expense updateExpenseById(Long id, Expense updatedExpense) {
	    	   Expense expense= expenserepository.findById(id).orElse(null);
	    	   if (expense != null) {
	               expense.setAmount(updatedExpense.getAmount());
	               expense.setCategory(updatedExpense.getCategory());
	               expense.setDate(updatedExpense.getDate());
	               expense.setDescription(updatedExpense.getDescription());

	               return expenserepository.save(expense);
	           }

	           return null;
	       }
	      
	      
	      public void deleteExpense(Long id) {
	    	    expenserepository.deleteById(id);
	       }
	      public List<Expense> getExpensesByUserId(Long userId) {
	          return expenserepository.findByUserId(userId);
	      }
	      

} 
