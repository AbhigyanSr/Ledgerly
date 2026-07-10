package com.ledgerly.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.ledgerly.dto.ExpenseRequest;
import com.ledgerly.model.Expense;
import com.ledgerly.service.ExpenseService;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping
    public Expense addExpense(@RequestBody ExpenseRequest request) {
        return expenseService.addExpense(request);
    }

    @PutMapping("/{id}")
    public Expense updateExpense(@PathVariable Long id, @RequestBody ExpenseRequest request){
        return expenseService.updateExpense(id, request);
    }
    
    @GetMapping
    public List<Expense> getExpense(){
        return expenseService.getExpense();
    }
        
}