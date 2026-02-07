package com.bitx.wiki.model.business.enums;

/**
 * Status values for Build entities in R2D value stream.
 */
public enum BuildStatus {
    PENDING,
    IN_PROGRESS,
    SUCCESS,
    FAILED,
    CANCELLED,
    UNSTABLE
}
