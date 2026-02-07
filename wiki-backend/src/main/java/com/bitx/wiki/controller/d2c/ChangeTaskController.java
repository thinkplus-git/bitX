package com.bitx.wiki.controller.d2c;

import com.bitx.wiki.model.business.d2c.ChangeTask;
import com.bitx.wiki.model.business.enums.ChangeTaskStatus;
import com.bitx.wiki.service.d2c.ChangeTaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/workspaces/{workspaceId}/d2c/change-tasks")
@CrossOrigin(origins = "*")
public class ChangeTaskController {

    private final ChangeTaskService changeTaskService;

    public ChangeTaskController(ChangeTaskService changeTaskService) {
        this.changeTaskService = changeTaskService;
    }

    @GetMapping
    public ResponseEntity<List<ChangeTask>> getAll(@PathVariable String workspaceId,
            @RequestParam(required = false) ChangeTaskStatus status,
            @RequestParam(required = false) String changeId,
            @RequestParam(required = false) String search) {
        List<ChangeTask> result;
        if (search != null && !search.isEmpty()) {
            result = changeTaskService.search(workspaceId, search);
        } else if (changeId != null && !changeId.isEmpty()) {
            result = changeTaskService.getByChangeId(workspaceId, changeId);
        } else if (status != null) {
            result = changeTaskService.getByStatus(workspaceId, status);
        } else {
            result = changeTaskService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChangeTask> getById(@PathVariable String workspaceId, @PathVariable String id) {
        return changeTaskService.getById(workspaceId, id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(changeTaskService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<ChangeTask> create(@PathVariable String workspaceId, @RequestBody ChangeTask changeTask) {
        return ResponseEntity.status(HttpStatus.CREATED).body(changeTaskService.create(workspaceId, changeTask));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChangeTask> update(@PathVariable String workspaceId, @PathVariable String id, @RequestBody ChangeTask changeTask) {
        return changeTaskService.update(workspaceId, id, changeTask).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String workspaceId, @PathVariable String id) {
        return changeTaskService.delete(workspaceId, id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
