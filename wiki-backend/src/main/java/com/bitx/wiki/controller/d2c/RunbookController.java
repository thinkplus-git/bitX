package com.bitx.wiki.controller.d2c;

import com.bitx.wiki.model.business.d2c.Runbook;
import com.bitx.wiki.model.business.enums.RunbookStatus;
import com.bitx.wiki.service.d2c.RunbookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/workspaces/{workspaceId}/d2c/runbooks")
@CrossOrigin(origins = "*")
public class RunbookController {

    private final RunbookService runbookService;

    public RunbookController(RunbookService runbookService) {
        this.runbookService = runbookService;
    }

    @GetMapping
    public ResponseEntity<List<Runbook>> getAll(@PathVariable String workspaceId,
            @RequestParam(required = false) RunbookStatus status,
            @RequestParam(required = false) String search) {
        List<Runbook> result;
        if (search != null && !search.isEmpty()) {
            result = runbookService.search(workspaceId, search);
        } else if (status != null) {
            result = runbookService.getByStatus(workspaceId, status);
        } else {
            result = runbookService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Runbook> getById(@PathVariable String workspaceId, @PathVariable String id) {
        return runbookService.getById(workspaceId, id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(runbookService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<Runbook> create(@PathVariable String workspaceId, @RequestBody Runbook runbook) {
        return ResponseEntity.status(HttpStatus.CREATED).body(runbookService.create(workspaceId, runbook));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Runbook> update(@PathVariable String workspaceId, @PathVariable String id, @RequestBody Runbook runbook) {
        return runbookService.update(workspaceId, id, runbook).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String workspaceId, @PathVariable String id) {
        return runbookService.delete(workspaceId, id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
