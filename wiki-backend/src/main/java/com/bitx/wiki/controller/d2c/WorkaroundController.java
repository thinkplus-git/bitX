package com.bitx.wiki.controller.d2c;

import com.bitx.wiki.model.business.d2c.Workaround;
import com.bitx.wiki.model.business.enums.WorkaroundStatus;
import com.bitx.wiki.service.d2c.WorkaroundService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/workspaces/{workspaceId}/d2c/workarounds")
@CrossOrigin(origins = "*")
public class WorkaroundController {

    private final WorkaroundService workaroundService;

    public WorkaroundController(WorkaroundService workaroundService) {
        this.workaroundService = workaroundService;
    }

    @GetMapping
    public ResponseEntity<List<Workaround>> getAll(@PathVariable String workspaceId,
            @RequestParam(required = false) WorkaroundStatus status,
            @RequestParam(required = false) String knownErrorId,
            @RequestParam(required = false) String search) {
        List<Workaround> result;
        if (search != null && !search.isEmpty()) {
            result = workaroundService.search(workspaceId, search);
        } else if (knownErrorId != null && !knownErrorId.isEmpty()) {
            result = workaroundService.getByKnownErrorId(workspaceId, knownErrorId);
        } else if (status != null) {
            result = workaroundService.getByStatus(workspaceId, status);
        } else {
            result = workaroundService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Workaround> getById(@PathVariable String workspaceId, @PathVariable String id) {
        return workaroundService.getById(workspaceId, id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(workaroundService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<Workaround> create(@PathVariable String workspaceId, @RequestBody Workaround workaround) {
        return ResponseEntity.status(HttpStatus.CREATED).body(workaroundService.create(workspaceId, workaround));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Workaround> update(@PathVariable String workspaceId, @PathVariable String id, @RequestBody Workaround workaround) {
        return workaroundService.update(workspaceId, id, workaround).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String workspaceId, @PathVariable String id) {
        return workaroundService.delete(workspaceId, id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
