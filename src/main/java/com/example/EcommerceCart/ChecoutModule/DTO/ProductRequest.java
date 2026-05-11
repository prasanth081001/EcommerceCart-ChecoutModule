package com.example.EcommerceCart.ChecoutModule.DTO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {
    private String name;
    private String brand;
    private BigDecimal price;
    private Integer stockQuantity;
    private String productImageUrl;
    private String description;
    private Long categoryId;
}
