package com.tradebeyond.service;

import com.tradebeyond.exception.ResourceNotFoundException;
import com.tradebeyond.repository.OrderRepository;
import com.tradebeyond.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public UserService(UserRepository userRepository, OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public void deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found: " + userId);
        }
        orderRepository.deleteByUser_UserId(userId);
        userRepository.deleteById(userId);
    }
}
