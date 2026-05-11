package com.example.EcommerceCart.ChecoutModule.DTO;

import lombok.Data;

@Data
public class AddressRequest {
    private String fullName;
    private String mobileNumber;
    private String addressLine;
    private String city;
    private String state;
    private String pincode;
    private String addressType;
    private Long userId;
}
