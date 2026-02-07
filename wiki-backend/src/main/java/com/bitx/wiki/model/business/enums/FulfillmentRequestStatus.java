package com.bitx.wiki.model.business.enums;

/**
 * Status values for FulfillmentRequest entities in R2F value stream.
 */
public enum FulfillmentRequestStatus {
    SUBMITTED,
    PENDING_APPROVAL,
    APPROVED,
    REJECTED,
    IN_PROGRESS,
    FULFILLED,
    CANCELLED,
    FAILED
}
