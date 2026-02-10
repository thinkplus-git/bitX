package com.bitx.wiki.dto;

/**
 * DTO for Digital Product health metrics.
 * Aggregates metrics from all IT4IT Value Streams.
 */
public record ProductHealthDTO(
    String productId,
    String productName,
    String status,
    ValueStreamMetrics s2p,
    ValueStreamMetrics r2d,
    ValueStreamMetrics r2f,
    ValueStreamMetrics d2c,
    int overallScore,
    String healthStatus
) {
    /**
     * Health status constants
     */
    public static final String HEALTHY = "HEALTHY";
    public static final String WARNING = "WARNING";
    public static final String CRITICAL = "CRITICAL";

    /**
     * Builder for ProductHealthDTO
     */
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String productId;
        private String productName;
        private String status;
        private ValueStreamMetrics s2p = new ValueStreamMetrics(0, 0, 0);
        private ValueStreamMetrics r2d = new ValueStreamMetrics(0, 0, 0);
        private ValueStreamMetrics r2f = new ValueStreamMetrics(0, 0, 0);
        private ValueStreamMetrics d2c = new ValueStreamMetrics(0, 0, 0);
        private int overallScore = 100;
        private String healthStatus = HEALTHY;

        public Builder productId(String productId) {
            this.productId = productId;
            return this;
        }

        public Builder productName(String productName) {
            this.productName = productName;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Builder s2p(ValueStreamMetrics s2p) {
            this.s2p = s2p;
            return this;
        }

        public Builder r2d(ValueStreamMetrics r2d) {
            this.r2d = r2d;
            return this;
        }

        public Builder r2f(ValueStreamMetrics r2f) {
            this.r2f = r2f;
            return this;
        }

        public Builder d2c(ValueStreamMetrics d2c) {
            this.d2c = d2c;
            return this;
        }

        public Builder overallScore(int overallScore) {
            this.overallScore = overallScore;
            return this;
        }

        public Builder healthStatus(String healthStatus) {
            this.healthStatus = healthStatus;
            return this;
        }

        public ProductHealthDTO build() {
            return new ProductHealthDTO(
                productId, productName, status,
                s2p, r2d, r2f, d2c,
                overallScore, healthStatus
            );
        }
    }
}
