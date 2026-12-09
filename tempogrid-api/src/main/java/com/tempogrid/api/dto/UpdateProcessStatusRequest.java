package com.tempogrid.api.dto;

import com.tempogrid.domain.ProcessStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateProcessStatusRequest(@NotNull ProcessStatus status) {
}