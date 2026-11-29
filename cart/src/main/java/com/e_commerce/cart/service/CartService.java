package com.e_commerce.cart.service;

import com.e_commerce.cart.dto.CartRequest;
import com.e_commerce.cart.dto.CartResponse;
import java.util.List;

public interface CartService {
    CartResponse add(CartRequest request);
    List<CartResponse> getByUserId(Long userId);
    CartResponse updateQuantity(Long id, int quantity);
    void remove(Long id);
    void clearUserCart(Long userId);
}
