package com.tradebeyond.service;

import com.tradebeyond.dto.ProductResponse;
import com.tradebeyond.entity.Product;
import com.tradebeyond.exception.ResourceNotFoundException;
import com.tradebeyond.mapper.ProductMapper;
import com.tradebeyond.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public ProductResponse getProductById(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + productId));
        return productMapper.toResponse(product);
    }
}
