package com.bitx.wiki.model.business.enums;

/**
 * Status values for Deployment entities in R2D value stream.
 */
public enum DeploymentStatus {
    PENDING,
    IN_PROGRESS,
    SUCCESS,
    FAILED,
    ROLLED_BACK,
    CANCELLED
}
