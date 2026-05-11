package com.example.EcommerceCart.ChecoutModule.DTO;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CouponRequest {
    private String code;
    private String discountType;
    private BigDecimal discountValue;
    private LocalDate expiryDate;

}
