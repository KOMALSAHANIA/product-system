package com.java.assignment.ProductSystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class Product {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;


        @NotBlank(message = "Product name must not be empty")
        @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
        private String name;


        @Size(max = 255, message = "Description cannot exceed 255 characters")
        private String description;


        @NotNull(message = "Price must not be null")
        @Positive(message = "Price must be greater than zero")
        private Double price;

}

