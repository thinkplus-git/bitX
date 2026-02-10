package com.bitx.wiki.model.business.enums;

/**
 * Status values for Order entities in R2F value stream.
 */
public enum OrderStatus {
    DRAFT,
    PENDING,
    SUBMITTED,
    PENDING_APPROVAL,
    APPROVED,
    PROCESSING,
    COMPLETED,
    CANCELLED,
    FAILED
}
