package com.e_commerce.product.controller;

import com.e_commerce.product.dto.ProductRequest;
import com.e_commerce.product.dto.ProductResponse;
import com.e_commerce.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name="Products")
public class ProductController {
    private  ProductService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary="Create product")
    public ProductResponse create(@Valid @RequestBody ProductRequest request) { return service.create(request); }
    
    @GetMapping public List<ProductResponse> getAll() { return service.getAll(); }
    
    @GetMapping("/{id}") public ProductResponse getById(@PathVariable Long id) { return service.getById(id); }
    
    @PutMapping("/{id}") public ProductResponse update(@PathVariable Long id, @Valid @RequestBody ProductRequest request) { return service.update(id,request); }
    
    @Operation(summary="Delete product")
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { service.delete(id); }
}
