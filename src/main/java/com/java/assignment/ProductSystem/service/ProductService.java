package com.java.assignment.ProductSystem.service;

import com.java.assignment.ProductSystem.entity.Product;

import java.util.List;


public interface ProductService {
        List<Product> getAllProducts();
        Product getProductById(Long id);
        Product createProduct(Product product);
        Product updateProduct(Long id, Product product);
        void deleteProduct(Long id);
    }
