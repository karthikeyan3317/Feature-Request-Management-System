package com.training.featurerequest.service;

import com.training.featurerequest.model.FeatureRequest;
import com.training.featurerequest.model.RequestStatus;
import com.training.featurerequest.repository.FeatureRequestRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FeatureRequestService {
    private final FeatureRequestRepository repository;

    public FeatureRequestService(FeatureRequestRepository repository) {
        this.repository = repository;
    }

    public FeatureRequest create(FeatureRequest request) {
        request.setId(null);
        request.setStatus(RequestStatus.PENDING);
        return repository.save(request);
    }

    public List<FeatureRequest> getAll() {
        return repository.findAll();
    }

    public FeatureRequest getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Feature request not found: " + id));
    }

    public FeatureRequest update(String id, FeatureRequest input) {
        FeatureRequest existing = getById(id);
        existing.setTitle(input.getTitle());
        existing.setDescription(input.getDescription());
        existing.setCategory(input.getCategory());
        existing.setRequesterName(input.getRequesterName());
        return repository.save(existing);
    }

    public FeatureRequest updateStatus(String id, RequestStatus status) {
        FeatureRequest existing = getById(id);
        existing.setStatus(status);
        return repository.save(existing);
    }

    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Feature request not found: " + id);
        }
        repository.deleteById(id);
    }
}
