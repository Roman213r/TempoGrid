package com.tempogrid.service;

import com.tempogrid.domain.BusinessProcess;

import java.util.List;
import java.util.Map;

public interface ResourceAllocationClient {

    Map<String, Double> allocate(double totalCapacity, List<BusinessProcess> processes);
}