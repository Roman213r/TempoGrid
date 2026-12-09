package com.tempogrid.allocator.api.dto;

import java.util.Map;

public record AllocateResponse(Map<String, Double> allocation) {
}