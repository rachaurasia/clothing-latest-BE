
package com.example.shop.service;

import com.example.shop.model.OrderEntity;
import com.example.shop.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckoutService {
    private final OrderRepository orderRepository;

    public CheckoutService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderEntity saveOrder(OrderEntity order) {
        return orderRepository.save(order);
    }

    public List<OrderEntity> allOrders() { return orderRepository.findAll(); }
}
