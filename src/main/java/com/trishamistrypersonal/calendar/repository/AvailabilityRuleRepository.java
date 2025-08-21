package com.trishamistrypersonal.calendar.repository;

import com.trishamistrypersonal.calendar.model.AvailabilityRule;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface AvailabilityRuleRepository extends MongoRepository<AvailabilityRule, String> {

    // Fetch all availability rules for a given owner
    List<AvailabilityRule> findByOwnerId(String ownerId);
}