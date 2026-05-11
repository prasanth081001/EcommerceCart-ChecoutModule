package com.example.EcommerceCart.ChecoutModule.Entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Builder
@Getter
@Setter

public class CartDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime createdAt;
    private String cartStatus;
    @OneToOne
    @JoinColumn(name = "user_id")
    private UserDetails user;

    public CartDetails(){
        super();
    }

    public CartDetails(Long id, LocalDateTime createdAt, String cartStatus, UserDetails user) {
        super();
        this.id = id;
        this.createdAt = createdAt;
        this.cartStatus = cartStatus;
        this.user = user;
    }
}
