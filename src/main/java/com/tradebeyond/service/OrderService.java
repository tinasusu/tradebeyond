package com.tradebeyond.service;

import com.tradebeyond.dto.CreateOrderResponse;
import com.tradebeyond.dto.OrderRequest;
import com.tradebeyond.dto.OrderResponse;
import com.tradebeyond.dto.PatchOrderRequest;
import com.tradebeyond.entity.Order;
import com.tradebeyond.entity.Product;
import com.tradebeyond.exception.ResourceNotFoundException;
import com.tradebeyond.mapper.OrderMapper;
import com.tradebeyond.repository.OrderRepository;
import com.tradebeyond.repository.ProductRepository;
import com.tradebeyond.repository.UserRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository,
                        ProductRepository productRepository, OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderMapper = orderMapper;
    }

    @Transactional
    public CreateOrderResponse createOrder(OrderRequest request) {
        if (!userRepository.existsById(request.getUserId())) {
            throw new ResourceNotFoundException("User not found: " + request.getUserId());
        }
        if (!productRepository.existsById(request.getProductId())) {
            throw new ResourceNotFoundException("Product not found: " + request.getProductId());
        }

        Order order = orderMapper.toEntity(request);

        Order saved = orderRepository.save(order);
        CreateOrderResponse response = new CreateOrderResponse();
        response.setOrderId(saved.getOrderId());
        return response;
    }

    @Transactional
    public void patchOrder(Long orderId, PatchOrderRequest request) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + orderId));

        if (request.getOrderAmount() != null) {
            order.setOrderAmount(request.getOrderAmount());
        }
        if (request.getProductId() != null) {
            Product product = productRepository.findById(request.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + request.getProductId()));
            order.setProduct(product);
        }

        orderRepository.save(order);
    }

    @Transactional
    public void deleteOrder(Long orderId) {
        try {
            orderRepository.deleteById(orderId);
        } catch (EmptyResultDataAccessException e) {
            throw new ResourceNotFoundException("Order not found: " + orderId);
        }
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found: " + userId);
        }
        return orderRepository.findByUser_UserId(userId).stream()
                .map(order -> orderMapper.toResponse(order, calculateTotalCost(order)))
                .collect(Collectors.toList());
    }

    private BigDecimal calculateTotalCost(Order order) {
        Product product = order.getProduct();
        BigDecimal taxRate = product.getProductCategory().getTaxRate();
        return BigDecimal.valueOf(order.getOrderAmount())
                .multiply(product.getUnitPrice())
                .multiply(BigDecimal.ONE.add(taxRate));
    }

}
