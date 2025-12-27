package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;
// constructor
    public CategoryServiceImpl(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }
 
    public Category createCategory(Category c)
    {
        return categoryRepo.save(c);
    }
    // getall
    public List<Category>getAllCategories(){
        List<Category>categories=categoryRepo.findAll();
        if(categories.isEmpty()){
            throw new RuntimeException("No category found");
        }else{
            return categories;
        }
        
    }

    // @Override
    // public List<Category>getAllCategories(){
    //     return categoryRepo.findAll();
    // }



    public Category getCategoryById(Long id){
        Optional<Category>category=categoryRepo.findById(id);
        if(category.isPresent()){
            return category.get();
        }else{
            // throw new RuntimeException("Not found");
            // return categoryRepo.findAllById(id).orElse(null);
            return null;
        }
    }


    



// put
    public Category updateCategory(Long categoryId,Category updatedCategory)
    {
        Category existingCategory=categoryRepo.findById(categoryId).orElseThrow(()->new RuntimeException("Category not found"));
        //existingCategory.setCategoryId(updatedCategory.getCategoryId());
        existingCategory.setCategoryName(updatedCategory.getCategoryName());

        return categoryRepo.save(existingCategory);
    }
//delete
    public void deleteCategory(Long categoryId){
        if(!categoryRepo.existsById(categoryId)){
            throw new RuntimeException("Category not found");
        }
        categoryRepo.deleteById(categoryId);
    }

    // pagination
    // public Page<Category>getAllCategories(Pageable pageable){
    //     return categoryRepo.findAll(pageable);
    // }

    // public Optional<Category>getCategoryById(Long id){
    //     return categoryRepo.findById(id);
    // }

    public Page<Category> getPaginatedCategories(int page,int size)
    {
        Pageable pageable=PageRequest.of(page,size);
        return categoryRepo.findAll(pageable); 
    }
    

}