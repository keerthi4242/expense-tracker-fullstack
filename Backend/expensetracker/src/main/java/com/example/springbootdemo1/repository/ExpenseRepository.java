package com.example.springbootdemo1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springbootdemo1.model.Expense;

@Repository
public interface ExpenseRepository extends JpaRepository <Expense,Long>{
	List<Expense> findByUserId(Long userId);
}
