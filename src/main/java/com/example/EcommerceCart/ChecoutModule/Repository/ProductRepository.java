package com.example.EcommerceCart.ChecoutModule.Repository;

import com.example.EcommerceCart.ChecoutModule.Entity.ProductDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductDetails,Long> {
}
