package com.tempogrid.domain;

import java.time.Instant;
import java.util.UUID;

public class BusinessProcess {

    private final String id;
    private String name;
    private int priority;
    private double weight;
    private ProcessStatus status;
    private Instant updatedAt;

    public BusinessProcess(String name, int priority) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        setPriority(priority);
        this.status = ProcessStatus.ACTIVE;
        this.updatedAt = Instant.now();
    }

  public BusinessProcess(String id, String name, int priority, ProcessStatus status, Instant updatedAt) {
        this.id = id;
        this.name = name;
        setPriority(priority);
        this.status = status;
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        touch();
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        if (priority < 1 || priority > 10) {
            throw new IllegalArgumentException("Пріоритет має бути від 1 до 10");
        }
        this.priority = priority;
        this.weight = priority;
        touch();
    }

    public double getWeight() {
        return weight;
    }

    public ProcessStatus getStatus() {
        return status;
    }

    public void setStatus(ProcessStatus status) {
        this.status = status;
        touch();
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    private void touch() {
        this.updatedAt = Instant.now();
    }
}