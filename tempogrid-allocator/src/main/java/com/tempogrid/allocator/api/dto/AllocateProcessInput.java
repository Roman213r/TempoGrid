package com.tempogrid.allocator.api.dto;

import com.tempogrid.allocator.domain.ProcessStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AllocateProcessInput(
        @NotBlank String id,
        @Min(1) @Max(10) int priority,
        @NotNull ProcessStatus status
) {
    public double weight() {
        return priority;
    }
}