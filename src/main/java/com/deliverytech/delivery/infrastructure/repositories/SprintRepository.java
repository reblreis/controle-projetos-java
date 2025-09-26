package com.deliverytech.delivery.infrastructure.repositories;

import java.util.UUID;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.deliverytech.delivery.domain.models.Sprint;

public interface SprintRepository extends MongoRepository<Sprint, UUID> {

}
