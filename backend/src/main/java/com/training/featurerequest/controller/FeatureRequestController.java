package com.training.featurerequest.controller;

import com.training.featurerequest.model.FeatureRequest;
import com.training.featurerequest.model.RequestStatus;
import com.training.featurerequest.service.FeatureRequestService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class FeatureRequestController {
    private final FeatureRequestService service;

    public FeatureRequestController(FeatureRequestService service) {
        this.service = service;
    }

    @PostMapping
    public FeatureRequest create(@Valid @RequestBody FeatureRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<FeatureRequest> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public FeatureRequest getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public FeatureRequest update(@PathVariable String id, @Valid @RequestBody FeatureRequest request) {
        return service.update(id, request);
    }

    @PatchMapping("/{id}/status")
    public FeatureRequest updateStatus(@PathVariable String id, @RequestBody Map<String, String> body) {
        RequestStatus status = RequestStatus.valueOf(body.get("status").toUpperCase());
        return service.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
