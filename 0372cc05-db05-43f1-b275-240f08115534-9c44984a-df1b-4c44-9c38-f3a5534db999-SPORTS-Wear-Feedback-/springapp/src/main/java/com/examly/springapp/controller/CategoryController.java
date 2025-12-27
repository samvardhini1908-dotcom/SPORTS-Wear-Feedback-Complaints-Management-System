package com.examly.springapp.controller;

import java.util.List;


import org.springframework.data.domain.Page;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController  {
    private final CategoryService categoryService;

    

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }


    @PostMapping
    public ResponseEntity<Category>createCategory(@RequestBody Category c){

        if(c.getCategoryName()==null || c.getCategoryName().trim().isEmpty()){
            return ResponseEntity.status(400).build();   
        }

        try{
            Category category=categoryService.createCategory(c);
            return ResponseEntity.status(201).body(category);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(400).build();
        }
    }


    @GetMapping
    public ResponseEntity<List<Category>>getAllCategories(){
        try{
            List<Category> categories=categoryService.getAllCategories();
            return ResponseEntity.status(200).body(categories);
        }
         catch(RuntimeException e)
            {
                return ResponseEntity.status(204).build();
            }
        catch(Exception e)
        {
            return ResponseEntity.status(204).build();
        }
    }
    

    @GetMapping("/{id}")
    public ResponseEntity<Category>getCategoryById(@PathVariable Long id){
        // try{
        //     Category category=categoryService.getCategoryById(id);
        //     return ResponseEntity.status(200).body(category);

        // }
        // catch(Exception e){
        //     return ResponseEntity.status(204).build();
        // }
        Category category=categoryService.getCategoryById(id);
        if(category==null)
        {
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.status(200).body(category);
    }



    @PutMapping("/{id}")
    public ResponseEntity<Category>updateCategory(
        @PathVariable Long id, @RequestBody Category category){
            try{
                Category updateCategory=categoryService.updateCategory(id,category);
                return ResponseEntity.status(200).body(updateCategory);
            }
            catch(RuntimeException e)
            {
                return ResponseEntity.status(204).build();
            }
            catch(Exception e)
            {
                return ResponseEntity.status(204).build();
            }
        
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteCategory(@PathVariable("id") Long categoryId){
            try{
                categoryService.deleteCategory(categoryId);
                return ResponseEntity.status(204).build();
            }
            catch(Exception e)
            {
                return ResponseEntity.status(500).build();
            }
        }
    
        @GetMapping("/page/{page}/{size}")
        public ResponseEntity<Page<Category>>getCategoriesPaginated(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "10") int size)

        {
            Page<Category>categoryPage =categoryService.getPaginatedCategories(page, size);
            if(categoryPage.isEmpty()){
                return ResponseEntity.status(404).build();
            }
            else{
                return ResponseEntity.status(200).body(categoryPage);
            }
        }

    
}
