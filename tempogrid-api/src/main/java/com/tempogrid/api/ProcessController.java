package com.tempogrid.api;

import com.tempogrid.api.dto.CreateProcessRequest;
import com.tempogrid.api.dto.DashboardResponse;
import com.tempogrid.api.dto.ProcessView;
import com.tempogrid.api.dto.UpdateProcessStatusRequest;
import com.tempogrid.config.TempoGridProperties;
import com.tempogrid.domain.BusinessProcess;
import com.tempogrid.service.ProcessRegistry;
import com.tempogrid.service.TempoGridFacade;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ProcessController {

    private final ProcessRegistry registry;
    private final TempoGridFacade facade;
    private final TempoGridProperties properties;

    public ProcessController(ProcessRegistry registry, TempoGridFacade facade, TempoGridProperties properties) {
        this.registry = registry;
        this.facade = facade;
        this.properties = properties;
    }

    @GetMapping("/dashboard")
    public DashboardResponse dashboard() {
        return facade.dashboard();
    }

    @PostMapping("/processes")
    @ResponseStatus(HttpStatus.CREATED)
    public ProcessView create(@Valid @RequestBody CreateProcessRequest request) {
        BusinessProcess process = registry.register(request.name(), request.priority());
        return facade.toView(process);
    }

    @PostMapping("/processes/{id}/events")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ProcessView recordEvent(@PathVariable String id) {
        return facade.recordEvent(id);
    }

    @PatchMapping("/processes/{id}/status")
    public ProcessView updateStatus(
            @PathVariable String id,
            @Valid @RequestBody UpdateProcessStatusRequest request) {
        return facade.updateStatus(id, request.status());
    }

    @GetMapping("/health/app")
    public String appHealth() {
        return "TempoGrid OK";
    }
}