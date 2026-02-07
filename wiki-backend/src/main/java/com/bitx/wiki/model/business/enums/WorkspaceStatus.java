package com.bitx.wiki.model.business.enums;

/**
 * Status of a workspace.
 */
public enum WorkspaceStatus {
    ACTIVE("Active - workspace is in use"),
    ARCHIVED("Archived - workspace is read-only"),
    SUSPENDED("Suspended - workspace access is temporarily disabled");

    private final String description;

    WorkspaceStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
