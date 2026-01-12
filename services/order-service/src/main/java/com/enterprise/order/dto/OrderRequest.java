package com.enterprise.order.dto;

import java.util.List;

/**
 * DTO representing an order creation request.  Contains a list of items.
 */
public class OrderRequest {
    private List<OrderItemDto> items;

    public List<OrderItemDto> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDto> items) {
        this.items = items;
    }
}
