package com.ledgerly.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ledgerly.model.Category;
import com.ledgerly.repository.CategoryRepository;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public Category addCategory(Category category){
        Category saveCategory = categoryRepository.save(category);
        return saveCategory;
    }
    public List<Category> getCategory(){
        return categoryRepository.findAll();
    }
}
