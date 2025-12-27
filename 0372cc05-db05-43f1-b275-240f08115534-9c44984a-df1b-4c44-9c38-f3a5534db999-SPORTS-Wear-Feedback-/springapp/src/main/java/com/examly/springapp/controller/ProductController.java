package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.User;
// import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    


    public ProductController(ProductService productService) {
        this.productService = productService;
    }



    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product p){
        try{
            Product product= productService.createProduct(p);
            return ResponseEntity.status(201).body(product);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    } 

    @GetMapping
    public ResponseEntity<List<Product>>getAllProducts(){
        try{
            List<Product>products=productService.getAllProducts();
            return ResponseEntity.status(200).body(products);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Product>getProductById(@PathVariable Long id){
        try{
            Product product=productService.getProductById(id);
            return ResponseEntity.status(200).body(product);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity<Product>updateProduct(@PathVariable Long id,@RequestBody Product product){
        try{
            Product updateProduct=productService.updateProduct(id, product);
            return ResponseEntity.status(200).body(updateProduct);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }
    

    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>>getProductByCategoryName(@PathVariable String categoryName){
        try{
            List<Product> pro=productService.getProductByCategoryName(categoryName);
            return ResponseEntity.status(200).body(pro);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(404).build();
        }
    }

    @GetMapping("/name/{productName}")
    public ResponseEntity<?>getProductByName(@PathVariable String productName){
        try{
            List<Product> product=productService.getProductByName(productName);
            return ResponseEntity.status(200).body(product);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    
            
        
    }


    @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteProduct(@PathVariable("id") Long productId){
            try{
                productService.deleteProduct(productId);
                return ResponseEntity.status(204).build();
            }
            catch(Exception e)
            {
                return ResponseEntity.status(500).build();
            }
        }
    
}
