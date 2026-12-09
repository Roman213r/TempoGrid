package com.tempogrid.allocator.api;

import com.tempogrid.allocator.api.dto.AllocateRequest;
import com.tempogrid.allocator.api.dto.AllocateResponse;
import com.tempogrid.allocator.service.WeightedResourceAllocator;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class AllocatorController {

    private final WeightedResourceAllocator allocator;

    public AllocatorController(WeightedResourceAllocator allocator) {
        this.allocator = allocator;
    }

    @PostMapping("/allocate")
    public AllocateResponse allocate(@Valid @RequestBody AllocateRequest request) {
        return new AllocateResponse(allocator.allocate(request.totalCapacity(), request.processes()));
    }
}