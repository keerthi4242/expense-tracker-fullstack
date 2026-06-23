package com.example.springbootdemo1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springbootdemo1.model.Income;
@Repository

public interface IncomeRepository extends JpaRepository <Income,Long> {
	List<Income> findByUserId(Long userId);

}
