package com.bitx.wiki.model.business.enums;

/**
 * Status values for OrderItem entities in R2F value stream.
 */
public enum OrderItemStatus {
    PENDING,
    PROCESSING,
    PROVISIONING,
    COMPLETED,
    FAILED,
    CANCELLED
}
