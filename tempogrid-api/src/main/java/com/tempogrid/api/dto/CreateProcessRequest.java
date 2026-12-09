package com.tempogrid.api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CreateProcessRequest(
        @NotBlank String name,
        @Min(1) @Max(10) int priority
) {
}