package com.scheduler.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.scheduler.model.Job;

import tools.jackson.databind.ObjectMapper;

@Service
@ConditionalOnProperty(name = "scheduler.dispatch.strategy", havingValue = "push")
public class PushDispatchStrategy implements JobDispatchStrategy {

    private final Logger logger = LoggerFactory.getLogger(PushDispatchStrategy.class);

    private final List<Integer> workerNodes = List.of(8090, 8091); // Simulated worker nodes
    private int workerNodeIndex = 0; // Starting index for round-robin load balancing

    private final RestClient restClient = RestClient.create(); // Simulated REST client for dispatching jobs
    private final JobQueueService jobQueueService;
    private final ObjectMapper objectMapper;

    PushDispatchStrategy(JobQueueService jobQueueService, ObjectMapper objectMapper) {
        this.jobQueueService = jobQueueService;
        this.objectMapper = objectMapper;
    }

    @Override
    @Scheduled(fixedDelay = 5000) // Dispatch every 5 seconds
    public void dispatch() {
        Job job = jobQueueService.dequeue();
        if (job != null) {
            int workerPort = getNextWorkerNode();
            logger.info("Dispatching job " + job.getId() + " to worker node on port " + workerPort);
            job.setStatus(com.scheduler.model.JobStatus.PROCESSING);

            ParameterizedTypeReference<List<String>> responseType = new ParameterizedTypeReference<>() {
            };

            List<String> response = restClient.post()
                    .uri("http://localhost:" + workerPort + "/api/process-job")
                    .body(job.getPayload())
                    .retrieve()
                    .toEntity(responseType)
                    .getBody();

            if (response != null) {
                logger.info("Job " + job.getId() + " completed with response: " + response);
                job.setStatus(com.scheduler.model.JobStatus.COMPLETED);
                job.setPayload(objectMapper.valueToTree(response)); // Update payload with response data
            }
        }
    }

    public int getNextWorkerNode() {
        // Simple round-robin load balancing
        if(workerNodeIndex >= workerNodes.size()) {
            workerNodeIndex = 0; // Reset index if it exceeds the list size
        }
        int workerPort = workerNodes.get(workerNodeIndex);
        workerNodeIndex++;
        return workerPort;
    }    
}