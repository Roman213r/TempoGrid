package com.tempogrid.service;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
public class AllocatorHealthProbe {

    private final RestClient restClient;

    public AllocatorHealthProbe(RestClient allocatorRestClient) {
        this.restClient = restClient;
    }

    public boolean isOnline() {
        try {
            Map<?, ?> body = restClient.get()
                    .uri("/actuator/health")
                    .retrieve()
                    .body(Map.class);
            if (body == null) {
                return false;
            }
            Object status = body.get("status");
            return "UP".equals(status);
        } catch (Exception e) {
            return false;
        }
    }
}