package com.e_commerce.cart.controller;

import com.e_commerce.cart.dto.CartRequest;
import com.e_commerce.cart.dto.CartResponse;
import com.e_commerce.cart.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Tag(name="Cart")
public class CartController {
    private  CartService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public CartResponse add(@Valid @RequestBody CartRequest request) { return service.add(request); }
    @GetMapping("/user/{userId}") public List<CartResponse> getByUser(@PathVariable Long userId) { return service.getByUserId(userId); }
    @PutMapping("/{id}/quantity") public CartResponse update(@PathVariable Long id,@RequestParam int quantity) { return service.updateQuantity(id,quantity); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void remove(@PathVariable Long id) { service.remove(id); }
    @DeleteMapping("/user/{userId}") @ResponseStatus(HttpStatus.NO_CONTENT) public void clear(@PathVariable Long userId) { service.clearUserCart(userId); }
}
