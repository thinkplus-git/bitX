package com.bitx.wiki.context;

/**
 * ThreadLocal holder for the current workspace context.
 * Used to provide workspace isolation across the application.
 */
public class WorkspaceContext {

    private static final ThreadLocal<String> currentWorkspaceId = new ThreadLocal<>();

    private WorkspaceContext() {
        // Utility class
    }

    /**
     * Get the current workspace ID.
     */
    public static String getCurrentWorkspaceId() {
        return currentWorkspaceId.get();
    }

    /**
     * Set the current workspace ID.
     */
    public static void setCurrentWorkspaceId(String workspaceId) {
        currentWorkspaceId.set(workspaceId);
    }

    /**
     * Clear the current workspace context.
     * Should be called after request processing is complete.
     */
    public static void clear() {
        currentWorkspaceId.remove();
    }

    /**
     * Check if a workspace context is set.
     */
    public static boolean hasWorkspaceContext() {
        return currentWorkspaceId.get() != null;
    }

    /**
     * Get the current workspace ID or throw if not set.
     */
    public static String requireCurrentWorkspaceId() {
        String workspaceId = currentWorkspaceId.get();
        if (workspaceId == null) {
            throw new IllegalStateException("No workspace context set");
        }
        return workspaceId;
    }
}
