package com.bitx.wiki.model.business.enums;

/**
 * Status values for TestExecution entities in R2D value stream.
 */
public enum TestExecutionStatus {
    PENDING,
    RUNNING,
    PASSED,
    FAILED,
    BLOCKED,
    SKIPPED,
    ERROR
}
