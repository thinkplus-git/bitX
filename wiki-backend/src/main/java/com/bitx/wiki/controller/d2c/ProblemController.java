package com.bitx.wiki.controller.d2c;

import com.bitx.wiki.model.business.d2c.Problem;
import com.bitx.wiki.model.business.enums.ProblemStatus;
import com.bitx.wiki.service.d2c.ProblemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/workspaces/{workspaceId}/d2c/problems")
@CrossOrigin(origins = "*")
public class ProblemController {

    private final ProblemService problemService;

    public ProblemController(ProblemService problemService) {
        this.problemService = problemService;
    }

    @GetMapping
    public ResponseEntity<List<Problem>> getAll(@PathVariable String workspaceId,
            @RequestParam(required = false) ProblemStatus status,
            @RequestParam(required = false) String search) {
        List<Problem> result;
        if (search != null && !search.isEmpty()) {
            result = problemService.search(workspaceId, search);
        } else if (status != null) {
            result = problemService.getByStatus(workspaceId, status);
        } else {
            result = problemService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Problem> getById(@PathVariable String workspaceId, @PathVariable String id) {
        return problemService.getById(workspaceId, id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(problemService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<Problem> create(@PathVariable String workspaceId, @RequestBody Problem problem) {
        return ResponseEntity.status(HttpStatus.CREATED).body(problemService.create(workspaceId, problem));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Problem> update(@PathVariable String workspaceId, @PathVariable String id, @RequestBody Problem problem) {
        return problemService.update(workspaceId, id, problem).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String workspaceId, @PathVariable String id) {
        return problemService.delete(workspaceId, id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
