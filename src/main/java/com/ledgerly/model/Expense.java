package com.ledgerly.model;
import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Expense {
    @Id
    @GeneratedValue
    private Long id;
    private float amount;
    private String spentOn;
    private LocalDate date;

    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;
    
    public Expense(float amount, String spentOn,LocalDate date, Category category){
        this.amount=amount;
        this.spentOn=spentOn;
        this.date=date;
        this.category=category;
    }
    public Expense(){}
    public Long getId() {
    return id;
    }

    public float getAmount(){
        return amount;
    }
    public String getSpentOn(){
        return spentOn;
    }
    public LocalDate getDate(){
        return date;
    }
        public Category getCategory() {
        return category;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public void setSpentOn(String spentOn) {
        this.spentOn = spentOn;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
