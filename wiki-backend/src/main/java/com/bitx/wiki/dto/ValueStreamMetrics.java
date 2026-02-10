package com.bitx.wiki.dto;

/**
 * Metrics for a single IT4IT Value Stream.
 * Used within ProductHealthDTO.
 */
public record ValueStreamMetrics(
    int total,
    int open,
    int critical
) {
    /**
     * Create empty metrics
     */
    public static ValueStreamMetrics empty() {
        return new ValueStreamMetrics(0, 0, 0);
    }

    /**
     * Check if this value stream has critical items
     */
    public boolean hasCritical() {
        return critical > 0;
    }

    /**
     * Check if this value stream has open items
     */
    public boolean hasOpen() {
        return open > 0;
    }
}
