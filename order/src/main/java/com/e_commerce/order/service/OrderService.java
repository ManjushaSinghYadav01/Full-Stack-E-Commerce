package com.e_commerce.order.service;

import com.e_commerce.order.dto.*;
import java.util.List;

public interface OrderService {
    OrderResponse checkout(CheckoutRequest request);
    OrderResponse getById(Long id);
    List<OrderResponse> getByUserId(Long userId);
}
