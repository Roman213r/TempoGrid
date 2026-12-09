package com.tempogrid.service;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Скользяче вікно для підрахунку подій/хв і виявлення відставання від цільового темпу.
 */
@Service
public class TempoTracker {

    private final Map<String, Deque<Instant>> eventsByProcess = new ConcurrentHashMap<>();

    public void recordEvent(String processId, Instant at) {
        eventsByProcess
                .computeIfAbsent(processId, k -> new ArrayDeque<>())
                .addLast(at);
    }

    public long countInWindow(String processId, int windowSeconds, Instant now) {
        Deque<Instant> events = eventsByProcess.get(processId);
        if (events == null) {
            return 0;
        }
        Instant cutoff = now.minusSeconds(windowSeconds);
        while (!events.isEmpty() && events.peekFirst().isBefore(cutoff)) {
            events.removeFirst();
        }
        return events.size();
    }

    public double eventsPerMinute(String processId, int windowSeconds, Instant now) {
        long count = countInWindow(processId, windowSeconds, now);
        return (count * 60.0) / windowSeconds;
    }
}