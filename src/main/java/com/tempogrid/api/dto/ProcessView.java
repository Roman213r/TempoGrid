package com.tempogrid.api.dto;

import com.tempogrid.domain.ProcessStatus;

import java.time.Instant;

public record ProcessView(
        String id,
        String name,
        int priority,
        ProcessStatus status,
        double eventsPerMinute,
        double allocatedCapacity,
        boolean tempoOk,
        Instant updatedAt
) {
}