package com.bitx.wiki.controller.r2f;

import com.bitx.wiki.model.business.r2f.UsageRecord;
import com.bitx.wiki.model.business.enums.UsageRecordStatus;
import com.bitx.wiki.service.r2f.UsageRecordService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for IT4IT UsageRecord operations.
 * Provides workspace-scoped CRUD endpoints.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2f/usage")
@CrossOrigin(origins = "*")
public class UsageRecordController {

    private final UsageRecordService usageRecordService;

    public UsageRecordController(UsageRecordService usageRecordService) {
        this.usageRecordService = usageRecordService;
    }

    @GetMapping
    public ResponseEntity<List<UsageRecord>> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) UsageRecordStatus status,
            @RequestParam(required = false) String subscriptionId,
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) LocalDateTime startDate,
            @RequestParam(required = false) LocalDateTime endDate) {
        List<UsageRecord> result;
        if (startDate != null && endDate != null) {
            result = usageRecordService.getByPeriod(workspaceId, startDate, endDate);
        } else if (subscriptionId != null && !subscriptionId.isEmpty()) {
            result = usageRecordService.getBySubscriptionId(workspaceId, subscriptionId);
        } else if (userId != null && !userId.isEmpty()) {
            result = usageRecordService.getByUserId(workspaceId, userId);
        } else if (status != null) {
            result = usageRecordService.getByStatus(workspaceId, status);
        } else {
            result = usageRecordService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsageRecord> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        return usageRecordService.getById(workspaceId, id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(usageRecordService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<UsageRecord> create(
            @PathVariable String workspaceId,
            @RequestBody UsageRecord usageRecord) {
        UsageRecord created = usageRecordService.create(workspaceId, usageRecord);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsageRecord> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody UsageRecord usageRecord) {
        return usageRecordService.update(workspaceId, id, usageRecord)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        if (usageRecordService.delete(workspaceId, id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
