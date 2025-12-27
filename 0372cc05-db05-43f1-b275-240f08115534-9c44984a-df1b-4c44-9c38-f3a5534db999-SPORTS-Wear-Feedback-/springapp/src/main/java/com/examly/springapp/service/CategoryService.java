package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.Category;

public interface CategoryService {
     
    Category createCategory(Category c);
    Category updateCategory(Long categoryId,Category updatedCategory);
    Category getCategoryById(Long id);
    List<Category>getAllCategories();
    void deleteCategory(Long categoryId);
    // Page<Category>getAllCategories(Pageable pageable);
    Page<Category> getPaginatedCategories(int page,int size);


}

