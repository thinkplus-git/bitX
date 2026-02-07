package com.bitx.wiki.controller.d2c;

import com.bitx.wiki.model.business.d2c.Change;
import com.bitx.wiki.model.business.enums.ChangeStatus;
import com.bitx.wiki.service.d2c.ChangeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/workspaces/{workspaceId}/d2c/changes")
@CrossOrigin(origins = "*")
public class ChangeController {

    private final ChangeService changeService;

    public ChangeController(ChangeService changeService) {
        this.changeService = changeService;
    }

    @GetMapping
    public ResponseEntity<List<Change>> getAll(@PathVariable String workspaceId,
            @RequestParam(required = false) ChangeStatus status,
            @RequestParam(required = false) String search) {
        List<Change> result;
        if (search != null && !search.isEmpty()) {
            result = changeService.search(workspaceId, search);
        } else if (status != null) {
            result = changeService.getByStatus(workspaceId, status);
        } else {
            result = changeService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Change> getById(@PathVariable String workspaceId, @PathVariable String id) {
        return changeService.getById(workspaceId, id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(changeService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<Change> create(@PathVariable String workspaceId, @RequestBody Change change) {
        return ResponseEntity.status(HttpStatus.CREATED).body(changeService.create(workspaceId, change));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Change> update(@PathVariable String workspaceId, @PathVariable String id, @RequestBody Change change) {
        return changeService.update(workspaceId, id, change).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String workspaceId, @PathVariable String id) {
        return changeService.delete(workspaceId, id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
