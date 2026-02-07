package com.bitx.wiki.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    private static final Logger log = LoggerFactory.getLogger(HealthController.class);

    @GetMapping
    public ResponseEntity<Map<String, Object>> healthCheck() {
        log.debug("GET /api/health - health check");
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "service", "wiki-backend",
                "timestamp", LocalDateTime.now().toString()
        ));
    }
}
