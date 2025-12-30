package com.java.assignment.ProductSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {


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
