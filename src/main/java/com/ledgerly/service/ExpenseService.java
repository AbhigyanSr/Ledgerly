package com.ledgerly.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.ledgerly.dto.ExpenseRequest;
import com.ledgerly.exception.CategoryNotFoundException;
import com.ledgerly.exception.ExpenseNotFoundException;
import com.ledgerly.model.Category;
import com.ledgerly.model.Expense;
import com.ledgerly.repository.CategoryRepository;
import com.ledgerly.repository.ExpenseRepository;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public Expense addExpense(ExpenseRequest request) {
        System.out.println("Category ID received: " + request.getCategoryId());
        Category category = categoryRepository
        .findById(request.getCategoryId())
        .orElseThrow(() -> new CategoryNotFoundException());
        
        Expense expense = new Expense(
                request.getAmount(),
                request.getSpentOn(),
                request.getDate(),
                category
        );
        return expenseRepository.save(expense);
    }

    public Expense updateExpense(Long id, ExpenseRequest request){
        Expense expense = expenseRepository
        .findById(id)
        .orElseThrow(()-> new ExpenseNotFoundException(id));

        Category category = categoryRepository
        .findById(request.getCategoryId())
        .orElseThrow(()-> new CategoryNotFoundException());

        expense.setAmount(request.getAmount());
        expense.setSpentOn(request.getSpentOn());
        expense.setDate(request.getDate());
        expense.setCategory(category);

        return expenseRepository.save(expense);
    }

    public List<Expense> getExpense(){
        return expenseRepository.findAll();
    }
}