package com.deliverytech.delivery.infrastructure.repositories;

import java.util.UUID;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.deliverytech.delivery.domain.models.Projeto;

public interface ProjetoRepository extends MongoRepository<Projeto, UUID> {

}
