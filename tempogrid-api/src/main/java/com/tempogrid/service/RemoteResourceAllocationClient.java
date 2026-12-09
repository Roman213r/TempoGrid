package com.tempogrid.service;

import com.tempogrid.domain.BusinessProcess;
import com.tempogrid.domain.ProcessStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class RemoteResourceAllocationClient implements ResourceAllocationClient {

    private final RestClient restClient;

    public RemoteResourceAllocationClient(RestClient allocatorRestClient) {
        this.restClient = allocatorRestClient;
    }

    @Override
    public Map<String, Double> allocate(double totalCapacity, List<BusinessProcess> processes) {
        List<AllocatorProcessPayload> payload = processes.stream()
                .map(p -> new AllocatorProcessPayload(p.getId(), p.getPriority(), p.getStatus()))
                .toList();
        AllocateResponse body = restClient.post()
                .uri("/api/v1/allocate")
                .contentType(MediaType.APPLICATION_JSON)
                .body(new AllocateRequest(totalCapacity, payload))
                .retrieve()
                .body(AllocateResponse.class);
        if (body == null || body.allocation() == null) {
            throw new IllegalStateException("Allocator повернув порожню відповідь");
        }
        return body.allocation();
    }

    private record AllocateRequest(double totalCapacity, List<AllocatorProcessPayload> processes) {
    }

    private record AllocatorProcessPayload(String id, int priority, ProcessStatus status) {
    }

    private record AllocateResponse(Map<String, Double> allocation) {
    }
}