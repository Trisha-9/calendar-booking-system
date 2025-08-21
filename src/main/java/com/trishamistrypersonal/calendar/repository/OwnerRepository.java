package com.trishamistrypersonal.calendar.repository;

import com.trishamistrypersonal.calendar.model.Owner;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OwnerRepository extends MongoRepository<Owner, String> {
}