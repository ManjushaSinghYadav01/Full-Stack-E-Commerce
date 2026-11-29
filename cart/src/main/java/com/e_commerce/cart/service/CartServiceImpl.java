package com.e_commerce.cart.service;

import com.e_commerce.cart.client.ProductClient;
import com.e_commerce.cart.dto.CartRequest;
import com.e_commerce.cart.dto.CartResponse;
import com.e_commerce.cart.dto.ProductResponse;
import com.e_commerce.cart.exception.ResourceNotFoundException;
import com.e_commerce.cart.model.CartItem;
import com.e_commerce.cart.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
    private  CartRepository repository;
    private  ProductClient productClient;

    @Override
    public CartResponse add(CartRequest request) {
        ProductResponse product = productClient.getProduct(request.getProductId());
        if (request.getQuantity() > product.getStock()) throw new IllegalArgumentException("Requested quantity exceeds available stock");
        CartItem item = repository.findByUserIdAndProductId(request.getUserId(), request.getProductId()).orElse(new CartItem());
        item.setUserId(request.getUserId()); item.setProductId(request.getProductId());
        item.setQuantity(item.getId() == null ? request.getQuantity() : item.getQuantity()+request.getQuantity());
        if (item.getQuantity() > product.getStock()) throw new IllegalArgumentException("Cart quantity exceeds available stock");
        return toResponse(repository.save(item), product);
    }

    @Override public List<CartResponse> getByUserId(Long userId) {
        return repository.findByUserId(userId).stream().map(item -> toResponse(item, productClient.getProduct(item.getProductId()))).toList();
    }
    @Override public CartResponse updateQuantity(Long id, int quantity) {
        if (quantity < 1) throw new IllegalArgumentException("Quantity must be at least 1");
        CartItem item = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cart item not found: "+id));
        ProductResponse product=productClient.getProduct(item.getProductId());
        if(quantity>product.getStock()) throw new IllegalArgumentException("Requested quantity exceeds available stock");
        item.setQuantity(quantity); return toResponse(repository.save(item),product);
    }
    @Override public void remove(Long id) { if(!repository.existsById(id)) throw new ResourceNotFoundException("Cart item not found: "+id); repository.deleteById(id); }
    @Override public void clearUserCart(Long userId) { repository.deleteAll(repository.findByUserId(userId)); }

    private CartResponse toResponse(CartItem item, ProductResponse product) {
        return new CartResponse(item.getId(),item.getUserId(),item.getProductId(),product.getName(),product.getPrice(),item.getQuantity(),product.getPrice()*item.getQuantity());
    }
}
