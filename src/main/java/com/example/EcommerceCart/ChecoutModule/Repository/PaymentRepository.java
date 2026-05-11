package com.example.EcommerceCart.ChecoutModule.Repository;

import com.example.EcommerceCart.ChecoutModule.Entity.PaymentTransactionDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<PaymentTransactionDetails,Long  > {
}
