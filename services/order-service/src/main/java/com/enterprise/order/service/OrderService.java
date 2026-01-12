package com.enterprise.order.service;

import com.enterprise.order.model.Order;
import com.enterprise.order.model.OrderItem;
import com.enterprise.order.model.OrderStatus;
import com.enterprise.order.repository.OrderRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service containing business logic for order creation and processing.  New
 * orders are assigned a unique order number and processed asynchronously to
 * simulate downstream fulfilment workflows.
 */
@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Order createOrder(List<OrderItem> items) {
        String orderNumber = UUID.randomUUID().toString();
        Order order = new Order(orderNumber);
        items.forEach(order::addItem);
        orderRepository.save(order);
        // Kick off asynchronous processing
        processOrder(order);
        return order;
    }

    @Async
    protected void processOrder(Order order) {
        try {
            // Simulate processing delay
            order.setStatus(OrderStatus.PROCESSING);
            orderRepository.save(order);
            Thread.sleep(2000);
            order.setStatus(OrderStatus.COMPLETED);
            orderRepository.save(order);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            order.setStatus(OrderStatus.FAILED);
            orderRepository.save(order);
        }
    }

    public Optional<Order> getOrder(Long id) {
        return orderRepository.findById(id);
    }

    public List<Order> getOrders() {
        return orderRepository.findAll();
    }
}
