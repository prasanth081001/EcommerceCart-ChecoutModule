package com.example.EcommerceCart.ChecoutModule.Service;


import com.example.EcommerceCart.ChecoutModule.DTO.*;

public interface CartService {
    CartResponse addToCartItem(AddToCartRequest request) ;
    CartResponse updateCartItem(Long cartItemId, UpdateCartRequest request);
    void removeCartItem(Long cartItemId);
    CartResponse viewCart(Long userId);
    OrderResponse checkout(CheckoutRequest request);

}
