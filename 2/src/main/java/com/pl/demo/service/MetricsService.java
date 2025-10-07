package com.pl.demo.service;

import com.pl.demo.dao.ApiCallRecordRepository;
import com.pl.demo.model.ApiCallRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
public class MetricsService {

    @Autowired
    private ApiCallRecordRepository repository;

    public ApiCallRecord saveCall(String endpoint, long durationMs) {
        ApiCallRecord r = new ApiCallRecord(endpoint, durationMs, Instant.now());
        return repository.save(r);
    }

    public List<Map<String, Object>> getTopEndpointsByAvgDuration(int limit) {
        List<Object[]> rows = repository.findTopEndpointsByAvgDuration(limit);
        List<Map<String,Object>> result = new ArrayList<>();
        for (Object[] row : rows) {
            String endpoint = (String) row[0];
            Double avg = ((Number) row[1]).doubleValue();
            Long cnt = ((Number) row[2]).longValue();
            Map<String,Object> m = new HashMap<>();
            m.put("endpoint", endpoint);
            m.put("avgDuration", avg);
            m.put("calls", cnt);
            result.add(m);
        }
        return result;
    }
}
