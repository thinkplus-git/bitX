package com.bitx.wiki.model.business.enums;

/**
 * Status values for Release entities in R2D value stream.
 */
public enum ReleaseStatus {
    DRAFT,
    PLANNING,
    IN_DEVELOPMENT,
    TESTING,
    READY,
    RELEASED,
    DEPLOYED,
    ROLLED_BACK,
    CANCELLED,
    ARCHIVED
}
