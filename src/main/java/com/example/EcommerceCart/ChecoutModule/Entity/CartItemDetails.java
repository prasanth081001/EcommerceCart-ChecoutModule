package com.example.EcommerceCart.ChecoutModule.Entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Entity
@Builder
@Getter
@Setter
public class CartItemDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer quantity;
    @ManyToOne
    @JoinColumn(name = "cart_id")
    private CartDetails cart;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private ProductDetails productDetails;

    public CartItemDetails(){
        super();
    }

    public CartItemDetails(Long id, Integer quantity, CartDetails cart, ProductDetails productDetails) {
        super();
        this.id = id;
        this.quantity = quantity;
        this.cart = cart;
        this.productDetails = productDetails;
    }
}
