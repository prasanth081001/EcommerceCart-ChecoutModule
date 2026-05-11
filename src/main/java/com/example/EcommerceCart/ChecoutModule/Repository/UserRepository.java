package com.example.EcommerceCart.ChecoutModule.Repository;

import com.example.EcommerceCart.ChecoutModule.Entity.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserDetails,Long> {
}
