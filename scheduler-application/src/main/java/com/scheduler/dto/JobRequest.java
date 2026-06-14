package com.scheduler.dto;

import jakarta.validation.constraints.NotBlank;
import tools.jackson.databind.JsonNode;

public record JobRequest(
        @NotBlank(message = "Job type must not be blank") String type,
        JsonNode payload
) {}
