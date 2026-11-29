package com.e_commerce.product.service;

import com.e_commerce.product.dto.ProductRequest;
import com.e_commerce.product.dto.ProductResponse;
import com.e_commerce.product.exception.ResourceNotFoundException;
import com.e_commerce.product.model.Product;
import com.e_commerce.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private  ProductRepository repository;

    @Override 
    public ProductResponse create(ProductRequest request) 
    { return toResponse(repository.save(toEntity(request))); 
    }
    
    @Override 
    public ProductResponse getById(Long id) 
    { return toResponse(repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: "+id)));
    }
    
    @Override public List<ProductResponse> getAll() 
    { return repository.findAll().stream().map(this::toResponse).toList();
    }
    
    @Override public ProductResponse update(Long id, ProductRequest request) {
        Product product = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: "+id));
        product.setName(request.getName()); product.setDescription(request.getDescription()); product.setPrice(request.getPrice()); product.setStock(request.getStock());
        return toResponse(repository.save(product));
    }
    @Override 
    public void delete(Long id) 
    { if (!repository.existsById(id)) throw new ResourceNotFoundException("Product not found: "+id); 
        repository.deleteById(id);
    }

    private Product toEntity(ProductRequest request) 
    { 
    	Product p=new Product();
    	p.setName(request.getName());
        p.setDescription(request.getDescription()); 
        p.setPrice(request.getPrice());
        p.setStock(request.getStock());
        return p; 
        }
    private ProductResponse toResponse(Product p) 
    { 
    	return new ProductResponse(p.getId(),p.getName(),p.getDescription(),p.getPrice(),p.getStock()); }
}
