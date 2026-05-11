package com.example.EcommerceCart.ChecoutModule.Service;

import com.example.EcommerceCart.ChecoutModule.DTO.*;
import com.example.EcommerceCart.ChecoutModule.Entity.*;
import com.example.EcommerceCart.ChecoutModule.Exception.InsufficientStockException;
import com.example.EcommerceCart.ChecoutModule.Exception.ResourceNotFoundException;
import com.example.EcommerceCart.ChecoutModule.Repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AllCartService implements CartService{


    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final CouponRepository couponRepository;
    private final OrdersRepository ordersRepository;
    private final OrderItemRepository orderItemRepository;
    private final PaymentRepository paymentTransactionRepository;

    public CartResponse addToCartItem(AddToCartRequest request){
        UserDetails userDetails=userRepository.findById(request.getUserId())
                .orElseThrow(()-> new ResourceNotFoundException("User not found"));
        ProductDetails productDetails=productRepository.findById(request.getProductId())
                .orElseThrow(()->new ResourceNotFoundException("Product not found"));
        CartDetails cart=cartRepository.findByUserId(userDetails.getId())
                .orElseGet(()->{
                    CartDetails newcart=CartDetails.builder().user(userDetails).createdAt(LocalDateTime.now())
                            .cartStatus("Active").build();
                    return cartRepository.save(newcart);
                });
        CartItemDetails cartItem=cartItemRepository.findByCart_IdAndProductDetails_Id(cart.getId(),productDetails.getId())
                .orElse(new CartItemDetails());
        cartItem.setCart(cart);
        cartItem.setProductDetails(productDetails);
        if (cartItem.getQuantity()==null){
            cartItem.setQuantity(request.getQuantity());
        }else {
            cartItem.setQuantity(cartItem.getQuantity()+request.getQuantity());
        }
        cartItemRepository.save(cartItem);
        return buildCartResponse(cart);
    }


    public CartResponse updateCartItem(Long cartItemId, UpdateCartRequest request){
        CartItemDetails cartItemDetails=cartItemRepository.findById(cartItemId)
                .orElseThrow(()->new ResourceNotFoundException("Cart Item not found"));
        cartItemDetails.setQuantity(request.getQuantity());
        cartItemRepository.save(cartItemDetails);
        return buildCartResponse(cartItemDetails.getCart());
    }
    public void removeCartItem(Long cartItemId){
        CartItemDetails cartItemDetails=cartItemRepository.findById(cartItemId).orElseThrow(
                ()->new ResourceNotFoundException("Cart Item not found"));
        cartItemRepository.delete(cartItemDetails);
    }
    public CartResponse viewCart(Long userId){
        CartDetails cart=cartRepository.findByUserId(userId)
                .orElseThrow(()->new ResourceNotFoundException("Cart not found"));
        return buildCartResponse(cart);
    }
    @Transactional
    public OrderResponse checkout(CheckoutRequest request){
        CartDetails cart=cartRepository.findByUserId(request.getUserId())
                .orElseThrow(()->new ResourceNotFoundException("Cart not found"));
        List<CartItemDetails> cartItems=cartItemRepository.findByCartId(cart.getId());
        if (cartItems.isEmpty()){
            throw new RuntimeException("Cart is empty");
        }
        BigDecimal totalAmount=BigDecimal.ZERO;
        for (CartItemDetails item:cartItems) {
            ProductDetails product = item.getProductDetails();
            if (product.getStockQuantity() < item.getQuantity()) {
                throw new InsufficientStockException(product.getName() + "out of stock");
            }
            BigDecimal subtotal = product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            totalAmount = totalAmount.add(subtotal);
        }
            if (request.getCouponCode() != null) {

                CouponDetails coupon = couponRepository.findById(request.getCouponCode())
                        .orElseThrow(() -> new ResourceNotFoundException("Invalid coupon"));

                if ("PERCENTAGE".equalsIgnoreCase(coupon.getDiscountType())) {

                    BigDecimal discount = totalAmount.multiply(
                            coupon.getDiscountValue().divide(BigDecimal.valueOf(100))
                    );

                    totalAmount = totalAmount.subtract(discount);

                } else {

                    totalAmount = totalAmount.subtract(coupon.getDiscountValue());
                }
            }

            OrderDetails order = OrderDetails.builder()
                    .user(cart.getUser())
                    .status("PLACED")
                    .deliveryStatus("PROCESSING")
                    .trackingNumber(UUID.randomUUID().toString())
                    .totalAmount(totalAmount)
                    .createdAt(LocalDateTime.now())
                    .build();

            OrderDetails savedOrder = ordersRepository.save(order);

            for (CartItemDetails item : cartItems) {

                ProductDetails product = item.getProductDetails();

                product.setStockQuantity(
                        product.getStockQuantity() - item.getQuantity()
                );

                productRepository.save(product);

                OrderItemDetails orderItem = OrderItemDetails.builder()
                        .orderDetails(savedOrder)
                        .productDetails(product)
                        .quantity(item.getQuantity())
                        .price(product.getPrice())
                        .build();

                orderItemRepository.save(orderItem);
            }

            String paymentStatus = simulatePayment();

            PaymentTransactionDetails paymentTransaction = PaymentTransactionDetails.builder()
                    .orderDetails(savedOrder)
                    .paymentMethod(request.getPaymentMethod())
                    .paymentStatus(paymentStatus)
                    .transactionId(UUID.randomUUID().toString())
                    .paidAmount(totalAmount)
                    .createdAt(LocalDateTime.now())
                    .build();

            paymentTransactionRepository.save(paymentTransaction);

            if ("FAILED".equals(paymentStatus)) {

                for (CartItemDetails item : cartItems) {

                    ProductDetails product = item.getProductDetails();

                    product.setStockQuantity(
                            product.getStockQuantity() + item.getQuantity()
                    );

                    productRepository.save(product);
                }

                savedOrder.setStatus("FAILED");

                ordersRepository.save(savedOrder);

                throw new RuntimeException("Payment failed");
            }

        savedOrder.setStatus("SUCCESS");

        ordersRepository.save(savedOrder);

        cartItemRepository.deleteAll(cartItems);

        return OrderResponse.builder()
                .orderId(savedOrder.getId())
                .status(savedOrder.getStatus())
                .totalAmount(savedOrder.getTotalAmount())
                .trackingNumber(savedOrder.getTrackingNumber())
                .build();
    }

    private String simulatePayment() {
        return "success";
    }

    private CartResponse buildCartResponse(CartDetails cart) {

        List<CartItemDetails> cartItems = cartItemRepository.findByCartId(cart.getId());

        List<CartItemResponse> itemResponses = cartItems.stream()
                .map(item -> {

                    BigDecimal subtotal = item.getProductDetails()
                            .getPrice()
                            .multiply(BigDecimal.valueOf(item.getQuantity()));

                    return CartItemResponse.builder()
                            .productName(item.getProductDetails().getName())
                            .quantity(item.getQuantity())
                            .price(item.getProductDetails().getPrice())
                            .subtotal(subtotal)
                            .build();
                })
                .collect(Collectors.toList());

        BigDecimal totalPrice = itemResponses.stream()
                .map(CartItemResponse::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return CartResponse.builder()
                .cartId(cart.getId())
                .items(itemResponses)
                .totalPrice(totalPrice)
                .discountAmount(BigDecimal.ZERO)
                .finalPrice(totalPrice)
                .build();
    }
        }