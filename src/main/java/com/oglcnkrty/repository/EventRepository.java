package com.oglcnkrty.repository;

import com.oglcnkrty.entity.Event;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EventRepository extends MongoRepository<Event, String> {
}
