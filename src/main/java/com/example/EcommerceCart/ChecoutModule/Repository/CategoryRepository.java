package com.example.EcommerceCart.ChecoutModule.Repository;

import com.example.EcommerceCart.ChecoutModule.Entity.CategoryDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<CategoryDetails,Long> {
}
