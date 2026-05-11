package com.example.EcommerceCart.ChecoutModule.Controller;

import com.example.EcommerceCart.ChecoutModule.Entity.OrderDetails;
import com.example.EcommerceCart.ChecoutModule.Repository.OrdersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrdersRepository ordersRepository;
    @GetMapping("/history/{userId}")
    public Page<OrderDetails> getOrderHistory(@PathVariable Long userId, @RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "5")int size){
        return ordersRepository.findByUserId(userId, PageRequest.of(page,size));
    }
}
