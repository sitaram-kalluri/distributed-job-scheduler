package com.scheduler.service;

import com.scheduler.model.Job;

import tools.jackson.databind.JsonNode;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

@Service
public class JobQueueService {

    private final Logger logger = LoggerFactory.getLogger(JobQueueService.class);

    private final LinkedBlockingQueue<Job> queue = new LinkedBlockingQueue<>();
    private final Map<String, Job> jobStore = new ConcurrentHashMap<>();

    public Job enqueue(String type, JsonNode payload) {
        logger.info("Enqueuing job of type: " + type);
        Job job = new Job(type, payload);
        jobStore.put(job.getId(), job);
        queue.offer(job);
        return job;
    }

    public Job dequeue() {
        return queue.poll();
    }

    public Optional<Job> findById(String id) {
        logger.info("Finding job with ID: " + id);
        return Optional.ofNullable(jobStore.get(id));
    }
}
