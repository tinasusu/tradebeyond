package com.tradebeyond.repository;

import com.tradebeyond.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser_UserId(Long userId);

    @Transactional
    void deleteByUser_UserId(Long userId);
}
