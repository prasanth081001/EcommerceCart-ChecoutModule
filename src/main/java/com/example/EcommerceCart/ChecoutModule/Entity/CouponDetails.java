package com.example.EcommerceCart.ChecoutModule.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CouponDetails {
    @Id
    private String code;
    private String discountType;
    private BigDecimal discountValue;
    private LocalDate expiryDate;
}
