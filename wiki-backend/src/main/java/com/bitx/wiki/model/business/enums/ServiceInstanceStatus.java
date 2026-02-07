package com.bitx.wiki.model.business.enums;

/**
 * Status values for ServiceInstance entities in R2D value stream.
 */
public enum ServiceInstanceStatus {
    PROVISIONING,
    RUNNING,
    STOPPED,
    FAILED,
    MAINTENANCE,
    TERMINATED
}
