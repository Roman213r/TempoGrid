package com.tempogrid.allocator.service;

import com.tempogrid.allocator.api.dto.AllocateProcessInput;
import com.tempogrid.allocator.domain.ProcessStatus;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class WeightedResourceAllocator {

    public Map<String, Double> allocate(double totalCapacity, List<AllocateProcessInput> processes) {
        List<AllocateProcessInput> active = processes.stream()
                .filter(p -> p.status() == ProcessStatus.ACTIVE)
                .toList();

        double weightSum = active.stream().mapToDouble(AllocateProcessInput::weight).sum();
        Map<String, Double> allocation = new LinkedHashMap<>();

        if (weightSum <= 0 || active.isEmpty()) {
            return allocation;
        }

        double allocated = 0;
        for (int i = 0; i < active.size(); i++) {
            AllocateProcessInput process = active.get(i);
            double share;
            if (i == active.size() - 1) {
                share = Math.max(0, totalCapacity - allocated);
            } else {
                share = totalCapacity * (process.weight() / weightSum);
                share = Math.round(share * 100.0) / 100.0;
                allocated += share;
            }
            allocation.put(process.id(), share);
        }
        return allocation;
    }
}