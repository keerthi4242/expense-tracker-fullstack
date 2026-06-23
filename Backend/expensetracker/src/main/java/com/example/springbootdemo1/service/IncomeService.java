package com.example.springbootdemo1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springbootdemo1.model.Income;
import com.example.springbootdemo1.repository.IncomeRepository;

@Service
public class IncomeService {
        @Autowired
	 private  IncomeRepository incomerepository;
     
     public Income addIncome(Income income) {
  	   return incomerepository.save(income);
     }
   
    public List<Income> getallIncome() {
  	   return incomerepository.findAll();
     }
    
   
    public Income getIncomeById(Long id) {
  	   return incomerepository.findById(id).orElse(null);
     }
    
    public Income updateIncomeById(Long id, Income updatedIncome) {
  	   Income income= incomerepository.findById(id).orElse(null);
  	   if (income != null) {
             income.setAmount(updatedIncome.getAmount());
             income.setIncomeSource(updatedIncome.getIncomeSource());
             income.setDate(updatedIncome.getDate());
             income.setNotes(updatedIncome.getNotes());

             return incomerepository.save(income);
         }

         return null;
     }
    
    
    public void deleteIncome(Long id) {
  	    incomerepository.deleteById(id);
     }
    public List<Income> getIncomeByUserId(Long userId) {
        return incomerepository.findByUserId(userId);
    }
    
}
