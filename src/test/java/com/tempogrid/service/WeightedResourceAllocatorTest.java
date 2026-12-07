package com.tempogrid.service;

import com.tempogrid.domain.BusinessProcess;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WeightedResourceAllocatorTest {

    private final WeightedResourceAllocator allocator = new WeightedResourceAllocator();

    @Test
    void distributesCapacityByPriority() {
        BusinessProcess a = new BusinessProcess("A", 8);
        BusinessProcess b = new BusinessProcess("B", 2);
        Map<String, Double> result = allocator.allocate(100, List.of(a, b));
        assertEquals(80.0, result.get(a.getId()));
        assertEquals(20.0, result.get(b.getId()));
    }

    @Test
    void ignoresPausedProcesses() {
        BusinessProcess a = new BusinessProcess("A", 5);
        BusinessProcess b = new BusinessProcess("B", 5);
        b.setStatus(com.tempogrid.domain.ProcessStatus.PAUSED);
        Map<String, Double> result = allocator.allocate(100, List.of(a, b));
        assertEquals(1, result.size());
        assertTrue(result.get(a.getId()) >= 99);
    }
}