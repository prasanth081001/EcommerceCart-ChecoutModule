package com.example.EcommerceCart.ChecoutModule.DTO;

import lombok.Data;

@Data
public class CheckoutRequest {
    private Long userId;
    private String couponCode;
    private String paymentMethod;
    private Long addressId;

}
