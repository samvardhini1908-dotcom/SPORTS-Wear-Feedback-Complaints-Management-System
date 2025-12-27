package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;


import com.examly.springapp.model.Product;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService 
{
    private final ProductRepo productRepo;

    public ProductServiceImpl(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }


    public Product createProduct(Product p)
    {
        return productRepo.save(p);
    }

    public List<Product>getAllProducts(){
        // List<Product>products=productRepo.findAll();

        // if(products.isEmpty()){
        //     throw new RuntimeException("No product found");
        // }
        // else{
        //     return products;
        // }

        return productRepo.findAll();
    }

    public Product getProductById(Long id)
    {
        Optional<Product>product=productRepo.findById(id);
        if(product.isPresent()){
            return product.get();
        }
        else{
            throw new RuntimeException("Product not found");
        }
    }

    public Product updateProduct(Long id,Product updatedProduct)
    {
        Product existingProduct=productRepo.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
        existingProduct.setProductName(updatedProduct.getProductName());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setCategory(updatedProduct.getCategory());

        return productRepo.save(existingProduct);

    }

    public List<Product> getProductByCategoryName(String categoryName)
    {
        List<Product>product=productRepo.findByCategory_CategoryName(categoryName);
        if(product.isEmpty()){
            throw new RuntimeException("Product not found");
        }
        
        return product;
    }


    public List<Product> getProductByName(String productName)
    {
        Optional<List<Product>>product=productRepo.findByProductName(productName);
        if(product.isPresent() && !product.get().isEmpty()){
            return product.get();
        }
        else{
            throw new RuntimeException("No products found with name: "+productName);
        }
    }

    public void deleteProduct(Long productId){
        if(!productRepo.existsById(productId)){
            throw new RuntimeException("Product not found");
        }
        productRepo.deleteById(productId);
    }


    
    
}
