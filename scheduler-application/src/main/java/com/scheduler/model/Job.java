package com.scheduler.model;

import java.time.Instant;
import java.util.UUID;

import tools.jackson.databind.JsonNode;

public class Job {

    private final String id;
    private final String type;
    private JsonNode payload;
    private volatile JobStatus status;
    private final Instant createdAt;
    private volatile Instant updatedAt;

    public Job(String type, JsonNode payload) {
        this.id = UUID.randomUUID().toString();
        this.type = type;
        this.payload = payload;
        this.status = JobStatus.PENDING;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public JsonNode getPayload() {
        return payload;
    }

    public JobStatus getStatus() {
        return status;
    }

    public void setStatus(JobStatus status) {
        this.status = status;
        this.updatedAt = Instant.now();
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setPayload(JsonNode payload) {
        this.payload = payload;
    }
}
