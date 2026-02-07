package com.bitx.wiki.model.business.enums;

/**
 * Status of a requirement in its lifecycle.
 */
public enum RequirementStatus {
    DRAFT("Draft - initial state, under development"),
    APPROVED("Approved - reviewed and accepted"),
    IMPLEMENTED("Implemented - code complete"),
    VERIFIED("Verified - tested and confirmed");

    private final String description;

    RequirementStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
