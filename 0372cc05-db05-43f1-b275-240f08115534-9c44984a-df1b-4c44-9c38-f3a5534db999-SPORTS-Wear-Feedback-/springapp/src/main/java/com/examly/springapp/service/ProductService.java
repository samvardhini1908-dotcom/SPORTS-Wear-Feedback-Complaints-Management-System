package com.examly.springapp.service;

import java.util.List;


import com.examly.springapp.model.Product;

public interface ProductService {

    Product createProduct(Product p);
    List<Product>getAllProducts();
    Product getProductById(Long id);
    Product updateProduct(Long id,Product updatedProduct);
    List<Product> getProductByCategoryName(String categoryName);
    List<Product> getProductByName(String productName);
    void deleteProduct(Long productId);
    
}