package com.training.featurerequest.repository;

import com.training.featurerequest.model.FeatureRequest;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FeatureRequestRepository extends MongoRepository<FeatureRequest, String> {
}
