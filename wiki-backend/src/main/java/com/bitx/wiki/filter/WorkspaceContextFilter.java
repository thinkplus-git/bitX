package com.bitx.wiki.filter;

import com.bitx.wiki.context.WorkspaceContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * HTTP filter that extracts workspace context from the request.
 * Workspace ID can be provided via:
 * 1. Path variable: /api/workspaces/{workspaceId}/...
 * 2. Header: X-Workspace-Id
 */
@Component
@Order(1)
public class WorkspaceContextFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(WorkspaceContextFilter.class);

    private static final String WORKSPACE_HEADER = "X-Workspace-Id";
    private static final Pattern WORKSPACE_PATH_PATTERN = Pattern.compile("/api/workspaces/([^/]+)(?:/.*)?");

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            String workspaceId = extractWorkspaceId(request);
            if (workspaceId != null) {
                WorkspaceContext.setCurrentWorkspaceId(workspaceId);
                log.debug("Workspace context set: {}", workspaceId);
            }
            filterChain.doFilter(request, response);
        } finally {
            WorkspaceContext.clear();
        }
    }

    private String extractWorkspaceId(HttpServletRequest request) {
        // First try to extract from path
        String path = request.getRequestURI();
        Matcher matcher = WORKSPACE_PATH_PATTERN.matcher(path);
        if (matcher.matches()) {
            String workspaceId = matcher.group(1);
            // Exclude "workspaces" endpoint itself
            if (!isWorkspacesEndpoint(path, workspaceId)) {
                log.debug("Extracted workspace ID from path: {}", workspaceId);
                return workspaceId;
            }
        }

        // Fall back to header
        String headerValue = request.getHeader(WORKSPACE_HEADER);
        if (headerValue != null && !headerValue.isBlank()) {
            log.debug("Extracted workspace ID from header: {}", headerValue);
            return headerValue.trim();
        }

        return null;
    }

    private boolean isWorkspacesEndpoint(String path, String potentialWorkspaceId) {
        // Check if this is the workspaces management endpoint itself
        // e.g., GET /api/workspaces/{id} where {id} is actually a workspace ID
        // vs GET /api/workspaces which lists all workspaces
        return path.matches("/api/workspaces(/[^/]+)?$") &&
               !path.contains("/requirements") &&
               !path.contains("/definitions");
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        // Don't filter non-API requests or health checks
        return !path.startsWith("/api/") ||
               path.equals("/api/health") ||
               path.startsWith("/api/navigation") ||
               path.startsWith("/api/pages") ||
               path.startsWith("/api/search") ||
               path.startsWith("/api/definitions");
    }
}
