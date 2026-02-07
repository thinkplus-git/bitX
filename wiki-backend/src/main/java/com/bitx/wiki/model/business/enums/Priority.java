package com.bitx.wiki.model.business.enums;

/**
 * Priority levels for requirements.
 */
public enum Priority {
    CRITICAL("Critical - must be implemented immediately"),
    HIGH("High - important for next release"),
    MEDIUM("Medium - should be implemented soon"),
    LOW("Low - nice to have");

    private final String description;

    Priority(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
