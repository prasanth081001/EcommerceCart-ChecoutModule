package com.example.EcommerceCart.ChecoutModule.Repository;

import com.example.EcommerceCart.ChecoutModule.Entity.CartDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<CartDetails,Long> {
    Optional<CartDetails> findByUserId(Long userId);
}
