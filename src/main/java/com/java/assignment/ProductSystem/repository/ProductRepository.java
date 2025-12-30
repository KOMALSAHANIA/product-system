package com.java.assignment.ProductSystem.repository;


import com.java.assignment.ProductSystem.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Long> {
}
