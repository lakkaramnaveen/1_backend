package com.pl.demo.controller;

import com.pl.demo.model.ApiCallRecord;
import com.pl.demo.service.MetricsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class PerfController {

    @Autowired
    private MetricsService metricsService;

    private Random random = new Random();

    /**
     * Simulate the endpoint and record the duration.
     * Example: GET /api/test/1
     */
    @GetMapping("/test/{id}")
    public ResponseEntity<?> testEndpoint(@PathVariable String id) throws InterruptedException {
    	
        String endpoint = "/api/test/" + id;

        // Generate random duration between 50 and 2000 ms
        long duration = 50 + random.nextInt(2000 - 50 + 1);

        // Simulate delay (optional) to emulate slow/fast endpoints
        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        ApiCallRecord record = metricsService.saveCall(endpoint, duration);

        Map<String, Object> resp = Map.of(
            "endpoint", record.getEndpoint(),
            "durationMs", record.getDurationMs(),
            "timestamp", record.getTimestamp()
        );

        return ResponseEntity.ok(resp);
    }

    /**
     * Returns top N slowest endpoints by average duration (default 3).
     */
    @GetMapping("/metrics")
    public ResponseEntity<List<Map<String, Object>>> metrics(@RequestParam(defaultValue = "3") int top) {
        List<Map<String, Object>> topEndpoints = metricsService.getTopEndpointsByAvgDuration(top);
        return ResponseEntity.ok(topEndpoints);
    }
}
