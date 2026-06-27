package com.ledgerly.dto;

import java.time.LocalDate;

public class ExpenseRequest {

    private float amount;
    private String spentOn;
    private LocalDate date;
    private Long categoryId;

    public ExpenseRequest() {
    }

    public ExpenseRequest(float amount,
                          String spentOn,
                          LocalDate date,
                          Long categoryId) {

        this.amount = amount;
        this.spentOn = spentOn;
        this.date = date;
        this.categoryId = categoryId;
    }

    public float getAmount() {
        return amount;
    }

    public String getSpentOn() {
        return spentOn;
    }

    public LocalDate getDate() {
        return date;
    }

    public Long getCategoryId() {
        return categoryId;
    }
}