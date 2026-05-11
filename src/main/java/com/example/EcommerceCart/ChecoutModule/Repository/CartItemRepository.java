package com.example.EcommerceCart.ChecoutModule.Repository;

import com.example.EcommerceCart.ChecoutModule.Entity.CartItemDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItemDetails,Long> {
    List<CartItemDetails> findByCartId(Long cartId);
    Optional<CartItemDetails> findByCart_IdAndProductDetails_Id(Long cartId,Long productId);
}
