package com.enterprise.order.dto;

import java.math.BigDecimal;

/**
 * DTO representing an order item received from the client.  Contains minimal
 * fields required to create an {@link com.enterprise.order.model.OrderItem}.
 */
public class OrderItemDto {
    private String productCode;
    private int quantity;
    private BigDecimal price;

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
