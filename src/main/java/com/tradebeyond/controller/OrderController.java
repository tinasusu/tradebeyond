package com.tradebeyond.controller;

import com.tradebeyond.dto.ApiResponse;
import com.tradebeyond.dto.CreateOrderResponse;
import com.tradebeyond.dto.OrderRequest;
import com.tradebeyond.dto.PatchOrderRequest;
import com.tradebeyond.dto.OrderResponse;
import com.tradebeyond.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CreateOrderResponse>> createOrder(@Valid @RequestBody OrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order created successfully", orderService.createOrder(request)));
    }

    @PatchMapping("/{order_id}")
    public ResponseEntity<ApiResponse<Void>> patchOrder(@PathVariable("order_id") Long orderId,
                                                     @Valid @RequestBody PatchOrderRequest request) {
        orderService.patchOrder(orderId, request);
        return ResponseEntity.ok(ApiResponse.success("Order updated successfully"));
    }

    @DeleteMapping("/{order_id}")
    public ResponseEntity<ApiResponse<Void>> deleteOrder(@PathVariable("order_id") Long orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.ok(ApiResponse.success("Order deleted successfully"));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrdersByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(ApiResponse.success("Orders retrieved successfully", orderService.getOrdersByUser(userId)));
    }
}
