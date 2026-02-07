package com.bitx.wiki.model.business.enums;

/**
 * Status values for UsageRecord entities in R2F value stream.
 */
public enum UsageRecordStatus {
    RECORDED,
    PROCESSED,
    BILLED,
    DISPUTED,
    ADJUSTED
}
