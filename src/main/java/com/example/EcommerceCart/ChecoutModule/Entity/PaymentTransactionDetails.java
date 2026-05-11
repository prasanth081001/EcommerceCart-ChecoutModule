package com.example.EcommerceCart.ChecoutModule.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentTransactionDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String paymentMethod;
    private String paymentStatus;
    private String transactionId;
    private BigDecimal paidAmount;
    private LocalDateTime createdAt;
    @OneToOne
    @JoinColumn(name = "order_id")
    private OrderDetails orderDetails;
}
