package com.e_commerce.order.service;

import com.e_commerce.order.client.CartClient;
import com.e_commerce.order.client.UserClient;
import com.e_commerce.order.dto.*;
import com.e_commerce.order.exception.ResourceNotFoundException;
import com.e_commerce.order.model.Order;
import com.e_commerce.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private  OrderRepository repository;
    private  UserClient userClient;
    private  CartClient cartClient;

    @Override
    public OrderResponse checkout(CheckoutRequest request) {
        userClient.getUser(request.getUserId());
        List<CartResponse> cart = cartClient.getCart(request.getUserId());
        if (cart.isEmpty()) throw new IllegalArgumentException("Cart is empty");
        double total = cart.stream().mapToDouble(CartResponse::getSubtotal).sum();
        Order order=new Order(); order.setUserId(request.getUserId()); order.setTotalAmount(total); order.setStatus("CREATED"); order.setCreatedAt(Instant.now());
        Order saved=repository.save(order); cartClient.clearCart(request.getUserId()); return toResponse(saved);
    }

    @Override public OrderResponse getById(Long id) { return toResponse(repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found: "+id))); }
    @Override public List<OrderResponse> getByUserId(Long userId) { return repository.findByUserId(userId).stream().map(this::toResponse).toList(); }
    private OrderResponse toResponse(Order o){return new OrderResponse(o.getId(),o.getUserId(),o.getTotalAmount(),o.getStatus(),o.getCreatedAt());}
}
