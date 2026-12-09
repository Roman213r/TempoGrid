package com.tempogrid.api.dto;

import java.util.List;
import java.util.Map;

public record DashboardResponse(
        String productVersion,
        boolean allocatorOnline,
        double totalCapacity,
        double targetThroughputPerMinute,
        int windowSeconds,
        Map<String, Double> allocation,
        List<ProcessView> processes
) {
}