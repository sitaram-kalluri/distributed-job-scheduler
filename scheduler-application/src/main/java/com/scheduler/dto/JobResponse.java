package com.scheduler.dto;

import com.scheduler.model.Job;
import com.scheduler.model.JobStatus;

import tools.jackson.databind.JsonNode;

import java.time.Instant;

public record JobResponse(
        String id,
        String type,
        JsonNode payload,
        JobStatus status,
        Instant createdAt,
        Instant updatedAt) {
    public static JobResponse from(Job job) {
        return new JobResponse(
                job.getId(),
                job.getType(),
                job.getPayload(),
                job.getStatus(),
                job.getCreatedAt(),
                job.getUpdatedAt());
    }
}
