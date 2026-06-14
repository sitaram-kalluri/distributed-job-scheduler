package com.example.workerapplication.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api")
public class JobProcessController {

    private static final Logger logger = LoggerFactory.getLogger(JobProcessController.class);

    @PostMapping("/process-job")
    public ResponseEntity<List<String>> sortStrings(@RequestBody List<String> input) {
        logger.info("Received sort request with {} element(s)", input == null ? 0 : input.size());

        if (input == null) {
            logger.warn("Sort request rejected: request body is null");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body must be a JSON array of strings");
        }

        List<String> sorted = new ArrayList<>(input);
        Collections.sort(sorted);
        logger.info("Sorted result: {}", sorted);
        return ResponseEntity.ok(sorted);
    }
}