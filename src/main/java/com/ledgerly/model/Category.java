package com.ledgerly.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Category{
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    public Category(String name){
        this.name=name;
    }

    public Category(){}

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

}