package com.bitx.wiki.model.business.enums;

/**
 * Types of requirements in the system.
 */
public enum RequirementType {
    BUSINESS("Business requirement - high-level business need"),
    FUNCTIONAL("Functional requirement - specific behavior or function"),
    NON_FUNCTIONAL("Non-functional requirement - quality attribute or constraint");

    private final String description;

    RequirementType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
