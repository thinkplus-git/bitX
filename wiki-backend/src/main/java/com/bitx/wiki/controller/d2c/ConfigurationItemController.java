package com.bitx.wiki.controller.d2c;

import com.bitx.wiki.model.business.d2c.ConfigurationItem;
import com.bitx.wiki.model.business.enums.ConfigurationItemStatus;
import com.bitx.wiki.service.d2c.ConfigurationItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/workspaces/{workspaceId}/d2c/configuration-items")
@CrossOrigin(origins = "*")
public class ConfigurationItemController {

    private final ConfigurationItemService configurationItemService;

    public ConfigurationItemController(ConfigurationItemService configurationItemService) {
        this.configurationItemService = configurationItemService;
    }

    @GetMapping
    public ResponseEntity<List<ConfigurationItem>> getAll(@PathVariable String workspaceId,
            @RequestParam(required = false) ConfigurationItemStatus status,
            @RequestParam(required = false) String ciType,
            @RequestParam(required = false) String search) {
        List<ConfigurationItem> result;
        if (search != null && !search.isEmpty()) {
            result = configurationItemService.search(workspaceId, search);
        } else if (ciType != null && !ciType.isEmpty()) {
            result = configurationItemService.getByCiType(workspaceId, ciType);
        } else if (status != null) {
            result = configurationItemService.getByStatus(workspaceId, status);
        } else {
            result = configurationItemService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConfigurationItem> getById(@PathVariable String workspaceId, @PathVariable String id) {
        return configurationItemService.getById(workspaceId, id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(configurationItemService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<ConfigurationItem> create(@PathVariable String workspaceId, @RequestBody ConfigurationItem ci) {
        return ResponseEntity.status(HttpStatus.CREATED).body(configurationItemService.create(workspaceId, ci));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConfigurationItem> update(@PathVariable String workspaceId, @PathVariable String id, @RequestBody ConfigurationItem ci) {
        return configurationItemService.update(workspaceId, id, ci).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String workspaceId, @PathVariable String id) {
        return configurationItemService.delete(workspaceId, id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
