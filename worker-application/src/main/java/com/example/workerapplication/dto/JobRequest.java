package com.example.workerapplication.dto;

import java.time.Instant;

import tools.jackson.databind.JsonNode;

public record JobRequest(
        String id,
        String type,
        JsonNode payload,
        Instant createdAt,
        Instant updatedAt) {

        }