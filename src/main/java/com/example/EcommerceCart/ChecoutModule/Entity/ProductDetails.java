package com.example.EcommerceCart.ChecoutModule.Entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
public class ProductDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String brand;
    private BigDecimal price;
    private Integer stockQuantity;
    private String productImageurl;
    @Column(length = 1000)
    private String description;
    private Boolean isActive;
    private LocalDateTime createdAt;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private CategoryDetails categoryDetails;

    public ProductDetails (){
        super();
    }

    public ProductDetails(Long id, String name, String brand, BigDecimal price, Integer stockQuantity, String productImageurl, String description, Boolean isActive, LocalDateTime createdAt, CategoryDetails categoryDetails) {
        super();
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.productImageurl = productImageurl;
        this.description = description;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.categoryDetails = categoryDetails;
    }
}
