package com.example.EcommerceCart.ChecoutModule.Exception;

public class InsufficientStockException extends RuntimeException{
    public InsufficientStockException(String message){
        super(message);
    }
}
