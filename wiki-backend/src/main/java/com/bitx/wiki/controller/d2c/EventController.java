package com.bitx.wiki.controller.d2c;

import com.bitx.wiki.model.business.d2c.Event;
import com.bitx.wiki.model.business.enums.EventStatus;
import com.bitx.wiki.service.d2c.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/workspaces/{workspaceId}/d2c/events")
@CrossOrigin(origins = "*")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public ResponseEntity<List<Event>> getAll(@PathVariable String workspaceId,
            @RequestParam(required = false) EventStatus status,
            @RequestParam(required = false) String search) {
        List<Event> result;
        if (search != null && !search.isEmpty()) {
            result = eventService.search(workspaceId, search);
        } else if (status != null) {
            result = eventService.getByStatus(workspaceId, status);
        } else {
            result = eventService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getById(@PathVariable String workspaceId, @PathVariable String id) {
        return eventService.getById(workspaceId, id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(eventService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<Event> create(@PathVariable String workspaceId, @RequestBody Event event) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eventService.create(workspaceId, event));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Event> update(@PathVariable String workspaceId, @PathVariable String id, @RequestBody Event event) {
        return eventService.update(workspaceId, id, event).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String workspaceId, @PathVariable String id) {
        return eventService.delete(workspaceId, id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
