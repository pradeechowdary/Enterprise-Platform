package com.enterprise.order.model;

/**
 * Enumeration of order processing states.  Orders transition from NEW to
 * PROCESSING to either COMPLETED or FAILED.
 */
public enum OrderStatus {
    NEW,
    PROCESSING,
    COMPLETED,
    FAILED
}