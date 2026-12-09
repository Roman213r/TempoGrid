package com.tempogrid.service;

import com.tempogrid.domain.BusinessProcess;
import com.tempogrid.domain.ProcessStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ProcessRegistry {

    private final ConcurrentHashMap<String, BusinessProcess> processes = new ConcurrentHashMap<>();

    public BusinessProcess register(String name, int priority) {
        BusinessProcess process = new BusinessProcess(name, priority);
        processes.put(process.getId(), process);
        return process;
    }

    public List<BusinessProcess> list() {
        return new ArrayList<>(processes.values());
    }

    public Optional<BusinessProcess> find(String id) {
        return Optional.ofNullable(processes.get(id));
    }

    public BusinessProcess update(String id, String name, Integer priority, ProcessStatus status) {
        BusinessProcess process = processes.get(id);
        if (process == null) {
            throw new IllegalArgumentException("Процес не знайдено: " + id);
        }
        if (name != null) {
            process.setName(name);
        }
        if (priority != null) {
            process.setPriority(priority);
        }
        if (status != null) {
            process.setStatus(status);
        }
        return process;
    }
}