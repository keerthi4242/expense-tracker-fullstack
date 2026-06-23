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

import com.example.springbootdemo1.model.Income;
import com.example.springbootdemo1.service.IncomeService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/income")
public class Addincomecontroller {
	@Autowired
	     private IncomeService incomeservice;
	
	     @PostMapping("/addincome")
	public Income addIncome(@RequestBody Income income) {
	  	   return incomeservice.addIncome(income);
	     }
	     
	     @GetMapping("/getincome")
	     public List<Income> getallIncome() {
	    	   return incomeservice.getallIncome();
	       }
	     @GetMapping("/getincomebyid/{id}")
	     public Income getIncomeById(@PathVariable Long id) {
	    	   return incomeservice.getIncomeById(id);
	       }
	     @PutMapping("/updateincome/{id}")
	     public Income updateIncomeById(@PathVariable Long id, @RequestBody Income updatedIncome) {
	    	  return incomeservice.updateIncomeById(id,updatedIncome);
	     }
	     @DeleteMapping("/delete/{id}")
	     public void deleteIncome(@PathVariable Long id) {
	   	    incomeservice.deleteIncome(id);
	      }
	     

}
