package com.tempogrid.service;

import com.tempogrid.domain.BusinessProcess;
import com.tempogrid.domain.ProcessStatus;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Розподіл обмеженого пулу ресурсів між процесами пропорційно вазі (пріоритету).
 * Підходить для CPU/thread-pool/worker capacity у високонавантажених сервісах.
 */
@Service
public class WeightedResourceAllocator {

    public Map<String, Double> allocate(double totalCapacity, List<BusinessProcess> processes) {
        List<BusinessProcess> active = processes.stream()
                .filter(p -> p.getStatus() == ProcessStatus.ACTIVE)
                .toList();

        double weightSum = active.stream().mapToDouble(BusinessProcess::getWeight).sum();
        Map<String, Double> allocation = new LinkedHashMap<>();

        if (weightSum <= 0 || active.isEmpty()) {
            return allocation;
        }

        double allocated = 0;
        for (int i = 0; i < active.size(); i++) {
            BusinessProcess process = active.get(i);
            double share;
            if (i == active.size() - 1) {
                share = Math.max(0, totalCapacity - allocated);
            } else {
                share = totalCapacity * (process.getWeight() / weightSum);
                share = Math.round(share * 100.0) / 100.0;
                allocated += share;
            }
            allocation.put(process.getId(), share);
        }
        return allocation;
    }
}