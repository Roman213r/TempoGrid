package com.tempogrid.service;

import com.tempogrid.domain.BusinessProcess;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tags;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

@Component
public class TempoMetricsBinder {

    private final MeterRegistry registry;
    private final Map<String, Counter> eventCounters = new ConcurrentHashMap<>();
    private final Map<String, AtomicReference<Double>> tempoGauges = new ConcurrentHashMap<>();
    private final Map<String, AtomicReference<Double>> capacityGauges = new ConcurrentHashMap<>();

    public TempoMetricsBinder(MeterRegistry registry) {
        this.registry = registry;
    }

    public void onEvent(BusinessProcess process) {
        eventCounters
                .computeIfAbsent(process.getId(), id -> registry.counter(
                        "tempogrid.process.events",
                        Tags.of("process", process.getName(), "id", id)))
                .increment();
    }

    public void updateGauges(BusinessProcess process, double epm, double capacity) {
        String id = process.getId();
        Tags tags = Tags.of("process", process.getName(), "id", id);
        tempoGauges
                .computeIfAbsent(id, k -> {
                    AtomicReference<Double> ref = new AtomicReference<>(0.0);
                    registry.gauge("tempogrid.process.tempo_epm", tags, ref, AtomicReference::get);
                    return ref;
                })
                .set(epm);
        capacityGauges
                .computeIfAbsent(id, k -> {
                    AtomicReference<Double> ref = new AtomicReference<>(0.0);
                    registry.gauge("tempogrid.process.allocated_capacity", tags, ref, AtomicReference::get);
                    return ref;
                })
                .set(capacity);
    }
}