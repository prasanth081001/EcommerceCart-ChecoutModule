package com.example.EcommerceCart.ChecoutModule.Controller;

import com.example.EcommerceCart.ChecoutModule.DTO.*;
import com.example.EcommerceCart.ChecoutModule.Service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    @PostMapping("/add")
    public ResponseEntity<CartResponse> addToCart(
            @RequestBody AddToCartRequest request
            ){
        return new ResponseEntity<>(cartService.addToCartItem(request), HttpStatus.CREATED);
    }
    @PutMapping("/update/{cartItemId}")
    public ResponseEntity<CartResponse> updateCartItem(@PathVariable Long cartItemId, @RequestBody UpdateCartRequest request){
        return ResponseEntity.ok(cartService.updateCartItem(cartItemId,request));
    }
    @DeleteMapping("/remove/{cartItemId}")
    public ResponseEntity<String> removeCartItem(@PathVariable Long cartItemId){
        cartService.removeCartItem(cartItemId);
        return ResponseEntity.ok("cart item removed successfully");
    }
    @GetMapping("/{userId}")
    public ResponseEntity<CartResponse> viewCart(@PathVariable Long userId){
        return ResponseEntity.ok(cartService.viewCart(userId));
    }
    @PostMapping("/checkout")
    public ResponseEntity<OrderResponse> checkout(@RequestBody CheckoutRequest request){
        return ResponseEntity.ok(cartService.checkout(request));
    }
}
