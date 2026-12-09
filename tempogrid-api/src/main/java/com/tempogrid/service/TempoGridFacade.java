package com.tempogrid.service;

import com.tempogrid.api.dto.DashboardResponse;
import com.tempogrid.api.dto.ProcessView;
import com.tempogrid.config.TempoGridProperties;
import com.tempogrid.domain.BusinessProcess;
import com.tempogrid.domain.ProcessStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class TempoGridFacade {

    private final ProcessRegistry registry;
    private final ResourceAllocationClient allocator;
    private final TempoTracker tempoTracker;
    private final TempoGridProperties properties;
    private final TempoMetricsBinder metricsBinder;
    private final AllocatorHealthProbe allocatorHealthProbe;

    public TempoGridFacade(
            ProcessRegistry registry,
            ResourceAllocationClient allocator,
            TempoTracker tempoTracker,
            TempoGridProperties properties,
            TempoMetricsBinder metricsBinder,
            AllocatorHealthProbe allocatorHealthProbe) {
        this.registry = registry;
        this.allocator = allocator;
        this.tempoTracker = tempoTracker;
        this.properties = properties;
        this.metricsBinder = metricsBinder;
        this.allocatorHealthProbe = allocatorHealthProbe;
    }

    public DashboardResponse dashboard() {
        List<BusinessProcess> processes = registry.list();
        boolean allocatorOnline = allocatorHealthProbe.isOnline();
        Map<String, Double> allocation = allocatorOnline
                ? allocator.allocate(properties.getResources().getTotalCapacity(), processes)
                : Map.of();
        List<ProcessView> views = processes.stream().map(p -> toView(p, allocation)).toList();
        return new DashboardResponse(
                properties.getProductVersion(),
                allocatorOnline,
                properties.getResources().getTotalCapacity(),
                properties.getTempo().getTargetThroughputPerMinute(),
                properties.getTempo().getWindowSeconds(),
                allocation,
                views);
    }

    public ProcessView updateStatus(String processId, ProcessStatus status) {
        BusinessProcess process = registry.update(processId, null, null, status);
        return toView(process);
    }

    public ProcessView recordEvent(String processId) {
        BusinessProcess process = registry.find(processId)
                .orElseThrow(() -> new IllegalArgumentException("Процес не знайдено: " + processId));
        Instant now = Instant.now();
        tempoTracker.recordEvent(processId, now);
        metricsBinder.onEvent(process);
        return toView(process);
    }

    public ProcessView toView(BusinessProcess process) {
        Map<String, Double> allocation = allocator.allocate(
                properties.getResources().getTotalCapacity(),
                registry.list());
        return toView(process, allocation);
    }

    private ProcessView toView(BusinessProcess process, Map<String, Double> allocation) {
        Instant now = Instant.now();
        int window = properties.getTempo().getWindowSeconds();
        double epm = tempoTracker.eventsPerMinute(process.getId(), window, now);
        double target = properties.getTempo().getTargetThroughputPerMinute();
        boolean tempoOk = epm >= target * 0.8;
        double cap = allocation.getOrDefault(process.getId(), 0.0);
        metricsBinder.updateGauges(process, epm, cap);
        return new ProcessView(
                process.getId(),
                process.getName(),
                process.getPriority(),
                process.getStatus(),
                Math.round(epm * 100.0) / 100.0,
                cap,
                tempoOk,
                process.getUpdatedAt());
    }
}