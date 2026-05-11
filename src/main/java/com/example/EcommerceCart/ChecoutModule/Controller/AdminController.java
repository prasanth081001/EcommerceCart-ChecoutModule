package com.example.EcommerceCart.ChecoutModule.Controller;

import com.example.EcommerceCart.ChecoutModule.DTO.*;
import com.example.EcommerceCart.ChecoutModule.Entity.*;
import com.example.EcommerceCart.ChecoutModule.Repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final CouponRepository couponRepository;
    private final AddressRepository addressRepository;

    @PostMapping("/user")
    public UserDetails createUser(@RequestBody UserRequest request){
        UserDetails user=UserDetails.builder().name(request.getName())
                .email(request.getEmail())
                .mobileNumber(request.getMobileNumber())
                .role("Customer").createdAt(LocalDateTime.now())
                .build();
        return userRepository.save(user);
    }
    @PostMapping("/category")
    public CategoryDetails createCategory(
            @RequestBody CategoryRequest request
    ) {

        CategoryDetails category = CategoryDetails.builder()
                .categoryName(request.getCategoryName())
                .description(request.getDescription())
                .build();

        return categoryRepository.save(category);
    }

    @PostMapping("/product")
    public ProductDetails createProduct(
            @RequestBody ProductRequest request
    ) {

        CategoryDetails category = categoryRepository.findById(
                request.getCategoryId()
        ).orElseThrow(() -> new RuntimeException("Category not found"));

        ProductDetails product = ProductDetails.builder()
                .name(request.getName())
                .brand(request.getBrand())
                .price(request.getPrice())
                .stockQuantity(request.getStockQuantity())
                .productImageurl(request.getProductImageUrl())
                .description(request.getDescription())
                .isActive(true)
                .createdAt(LocalDateTime.now())
                .categoryDetails(category)
                .build();

        return productRepository.save(product);
    }

    @PostMapping("/coupon")
    public CouponDetails createCoupon(
            @RequestBody CouponRequest request
    ) {

        CouponDetails coupon = CouponDetails.builder()
                .code(request.getCode())
                .discountType(request.getDiscountType())
                .discountValue(request.getDiscountValue())
                .expiryDate(request.getExpiryDate())
                .build();

        return couponRepository.save(coupon);
    }

    @PostMapping("/address")
    public AddressDetails createAddress(
            @RequestBody AddressRequest request
    ) {

        UserDetails user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        AddressDetails address = AddressDetails.builder()
                .fullName(request.getFullName())
                .mobileNumber(request.getMobileNumber())
                .addressLine(request.getAddressLine())
                .city(request.getCity())
                .state(request.getState())
                .pincode(request.getPincode())
                .addressType(request.getAddressType())
                .userDetails(user)
                .build();

        return addressRepository.save(address);
    }

}
