package com.enterprise.order.controller;

import com.enterprise.order.dto.OrderDto;
import com.enterprise.order.dto.OrderItemDto;
import com.enterprise.order.dto.OrderRequest;
import com.enterprise.order.model.OrderItem;
import com.enterprise.order.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * REST controller exposing order operations.  Orders may be created by any
 * authenticated user; listing all orders requires administrative privileges.
 */
@RestController
@RequestMapping("/api/orders")
@Tag(name = "Orders", description = "Endpoints for creating and retrieving orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @Operation(summary = "Create a new order", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<OrderDto> createOrder(@RequestBody OrderRequest request) {
        List<OrderItem> items = request.getItems().stream()
                .map(dto -> new OrderItem(dto.getProductCode(), dto.getQuantity(), dto.getPrice()))
                .collect(Collectors.toList());
        var order = orderService.createOrder(items);
        return ResponseEntity.created(URI.create("/api/orders/" + order.getId())).body(new OrderDto(order));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order details", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<OrderDto> getOrder(@PathVariable Long id) {
        Optional<com.enterprise.order.model.Order> order = orderService.getOrder(id);
        return order.map(o -> ResponseEntity.ok(new OrderDto(o)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "List all orders", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<List<OrderDto>> listOrders() {
        List<OrderDto> dtos = orderService.getOrders().stream().map(OrderDto::new).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
}
