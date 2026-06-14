package com.example.workerapplication.scheduler;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.client.RestClient;

import com.example.workerapplication.dto.JobRequest;

public class PullJobsScheduler {

    private final RestClient restClient = RestClient.create(); // Placeholder for actual RestClient implementation

    @Scheduled(fixedRate = 5000) // Schedule to run every 5 seconds
    public void pullJobs() {
        List<JobRequest> jobs = restClient.get()
                .uri("http://localhost:8080/api/jobs/poll")
                .retrieve()
                .body(new ParameterizedTypeReference<List<JobRequest>>() {});

        if (jobs != null) {
            for (JobRequest job : jobs) {
                processJob(job);
            }
        }
    }

    private void processJob(JobRequest job) {
        System.out.println("Processing job: " + job);
    }
    
}
