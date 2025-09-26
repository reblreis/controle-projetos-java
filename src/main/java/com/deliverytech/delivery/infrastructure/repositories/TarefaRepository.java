package com.deliverytech.delivery.infrastructure.repositories;

import java.util.UUID;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.deliverytech.delivery.domain.models.Tarefa;

public interface TarefaRepository extends MongoRepository<Tarefa, UUID> {

}
