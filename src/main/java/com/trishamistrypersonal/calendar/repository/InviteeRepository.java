package com.trishamistrypersonal.calendar.repository;

import com.trishamistrypersonal.calendar.model.Invitee;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface InviteeRepository extends MongoRepository<Invitee, String> {
}