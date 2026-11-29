package com.e_commerce.order.controller;

import com.e_commerce.order.dto.*;
import com.e_commerce.order.service.OrderService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(name="Orders")
public class OrderController {
    private  OrderService service;
    @PostMapping("/checkout") @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse checkout(@Valid @RequestBody CheckoutRequest request){return service.checkout(request);}
    @GetMapping("/{id}") public OrderResponse getById(@PathVariable Long id){return service.getById(id);}
    @GetMapping("/user/{userId}") public List<OrderResponse> getByUser(@PathVariable Long userId){return service.getByUserId(userId);}
}
