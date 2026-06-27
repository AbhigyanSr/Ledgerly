package com.ledgerly.controller;

import com.ledgerly.model.Category;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ledgerly.service.CategoryService;

@RestController
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping("/categories")
    public Category addCategories(@RequestBody Category category){
        Category saveCategory=categoryService.addCategory(category);
        return saveCategory;
    }
    
    @GetMapping("/categories")
    public List<Category> getCategories(){
        return categoryService.getCategory();
    }
}
