package com.example.EcommerceCart.ChecoutModule.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder
public class CategoryDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String categoryName;
    private String description;

    public CategoryDetails(){
        super();
    }

    public CategoryDetails(Long id, String categoryName, String description) {
       super();
        this.id = id;
        this.categoryName = categoryName;
        this.description = description;
    }
}
