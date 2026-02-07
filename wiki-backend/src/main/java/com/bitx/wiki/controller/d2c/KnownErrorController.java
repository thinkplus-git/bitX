package com.bitx.wiki.controller.d2c;

import com.bitx.wiki.model.business.d2c.KnownError;
import com.bitx.wiki.model.business.enums.KnownErrorStatus;
import com.bitx.wiki.service.d2c.KnownErrorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/workspaces/{workspaceId}/d2c/known-errors")
@CrossOrigin(origins = "*")
public class KnownErrorController {

    private final KnownErrorService knownErrorService;

    public KnownErrorController(KnownErrorService knownErrorService) {
        this.knownErrorService = knownErrorService;
    }

    @GetMapping
    public ResponseEntity<List<KnownError>> getAll(@PathVariable String workspaceId,
            @RequestParam(required = false) KnownErrorStatus status,
            @RequestParam(required = false) String search) {
        List<KnownError> result;
        if (search != null && !search.isEmpty()) {
            result = knownErrorService.search(workspaceId, search);
        } else if (status != null) {
            result = knownErrorService.getByStatus(workspaceId, status);
        } else {
            result = knownErrorService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<KnownError> getById(@PathVariable String workspaceId, @PathVariable String id) {
        return knownErrorService.getById(workspaceId, id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(knownErrorService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<KnownError> create(@PathVariable String workspaceId, @RequestBody KnownError knownError) {
        return ResponseEntity.status(HttpStatus.CREATED).body(knownErrorService.create(workspaceId, knownError));
    }

    @PutMapping("/{id}")
    public ResponseEntity<KnownError> update(@PathVariable String workspaceId, @PathVariable String id, @RequestBody KnownError knownError) {
        return knownErrorService.update(workspaceId, id, knownError).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String workspaceId, @PathVariable String id) {
        return knownErrorService.delete(workspaceId, id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
