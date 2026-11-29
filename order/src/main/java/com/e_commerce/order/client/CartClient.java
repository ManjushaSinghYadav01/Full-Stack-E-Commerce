package com.e_commerce.order.client;

import com.e_commerce.order.dto.CartResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@FeignClient(name="cart-service", url="${services.cart.url:http://localhost:8083}")
public interface CartClient {
    @GetMapping("/api/cart/user/{userId}")
    List<CartResponse> getCart(@PathVariable("userId") Long userId);

    @DeleteMapping("/api/cart/user/{userId}")
    void clearCart(@PathVariable("userId") Long userId);
}
