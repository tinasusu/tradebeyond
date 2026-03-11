package com.tradebeyond.controller;

import com.tradebeyond.dto.ApiResponse;
import com.tradebeyond.dto.ProductResponse;
import com.tradebeyond.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{product_id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProduct(@PathVariable("product_id") Long productId) {
        return ResponseEntity.ok(ApiResponse.success("Product retrieved successfully", productService.getProductById(productId)));
    }
}
