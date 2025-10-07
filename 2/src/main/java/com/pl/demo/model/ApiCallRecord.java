package com.pl.demo.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "api_call_records", indexes = {
    @Index(name = "idx_endpoint_ts", columnList = "endpoint, timestamp")
})
public class ApiCallRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String endpoint;

    // duration in milliseconds
    private long durationMs;

    private Instant timestamp;

    public ApiCallRecord() {}

    public ApiCallRecord(String endpoint, long durationMs, Instant timestamp) {
        this.endpoint = endpoint;
        this.durationMs = durationMs;
        this.timestamp = timestamp;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEndpoint() { return endpoint; }
    public void setEndpoint(String endpoint) { this.endpoint = endpoint; }
    public long getDurationMs() { return durationMs; }
    public void setDurationMs(long durationMs) { this.durationMs = durationMs; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
