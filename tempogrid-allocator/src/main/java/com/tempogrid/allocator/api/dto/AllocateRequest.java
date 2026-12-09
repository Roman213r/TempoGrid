package com.tempogrid.allocator.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record AllocateRequest(
        @Positive double totalCapacity,
        @NotEmpty @Valid List<AllocateProcessInput> processes
) {
}