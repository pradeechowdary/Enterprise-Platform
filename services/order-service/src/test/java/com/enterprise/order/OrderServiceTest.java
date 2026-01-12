package com.enterprise.order;

import com.enterprise.order.model.OrderItem;
import com.enterprise.order.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests the creation of orders.  Ensures that a new order is persisted and
 * assigned an identifier.
 */
@DataJpaTest
@Import(OrderService.class)
class OrderServiceTest {
    @Autowired
    private OrderService orderService;

    @Test
    void createOrder_ShouldPersistOrder() {
        OrderItem item = new OrderItem("SKU123", 2, new BigDecimal("19.99"));
        var order = orderService.createOrder(List.of(item));
        assertNotNull(order.getId());
    }
}
