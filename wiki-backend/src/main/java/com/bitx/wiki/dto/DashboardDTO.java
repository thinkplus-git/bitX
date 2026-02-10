package com.bitx.wiki.dto;

import java.util.List;

/**
 * Dashboard summary DTO for workspace-level overview.
 */
public record DashboardDTO(
    String workspaceId,
    String workspaceName,
    int totalProducts,
    int healthyProducts,
    int warningProducts,
    int criticalProducts,
    ValueStreamSummary s2pSummary,
    ValueStreamSummary r2dSummary,
    ValueStreamSummary r2fSummary,
    ValueStreamSummary d2cSummary,
    List<ProductHealthDTO> products
) {
    /**
     * Summary for each value stream
     */
    public record ValueStreamSummary(
        int total,
        int open,
        int critical
    ) {
        public static ValueStreamSummary empty() {
            return new ValueStreamSummary(0, 0, 0);
        }
    }

    /**
     * Builder for DashboardDTO
     */
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String workspaceId;
        private String workspaceName;
        private int totalProducts;
        private int healthyProducts;
        private int warningProducts;
        private int criticalProducts;
        private ValueStreamSummary s2pSummary = ValueStreamSummary.empty();
        private ValueStreamSummary r2dSummary = ValueStreamSummary.empty();
        private ValueStreamSummary r2fSummary = ValueStreamSummary.empty();
        private ValueStreamSummary d2cSummary = ValueStreamSummary.empty();
        private List<ProductHealthDTO> products = List.of();

        public Builder workspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }

        public Builder workspaceName(String workspaceName) {
            this.workspaceName = workspaceName;
            return this;
        }

        public Builder totalProducts(int totalProducts) {
            this.totalProducts = totalProducts;
            return this;
        }

        public Builder healthyProducts(int healthyProducts) {
            this.healthyProducts = healthyProducts;
            return this;
        }

        public Builder warningProducts(int warningProducts) {
            this.warningProducts = warningProducts;
            return this;
        }

        public Builder criticalProducts(int criticalProducts) {
            this.criticalProducts = criticalProducts;
            return this;
        }

        public Builder s2pSummary(ValueStreamSummary s2pSummary) {
            this.s2pSummary = s2pSummary;
            return this;
        }

        public Builder r2dSummary(ValueStreamSummary r2dSummary) {
            this.r2dSummary = r2dSummary;
            return this;
        }

        public Builder r2fSummary(ValueStreamSummary r2fSummary) {
            this.r2fSummary = r2fSummary;
            return this;
        }

        public Builder d2cSummary(ValueStreamSummary d2cSummary) {
            this.d2cSummary = d2cSummary;
            return this;
        }

        public Builder products(List<ProductHealthDTO> products) {
            this.products = products;
            return this;
        }

        public DashboardDTO build() {
            return new DashboardDTO(
                workspaceId, workspaceName,
                totalProducts, healthyProducts, warningProducts, criticalProducts,
                s2pSummary, r2dSummary, r2fSummary, d2cSummary,
                products
            );
        }
    }
}
