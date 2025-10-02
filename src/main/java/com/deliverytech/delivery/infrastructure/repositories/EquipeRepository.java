package com.deliverytech.delivery.infrastructure.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.deliverytech.delivery.domain.models.Equipe;

@Repository
public interface EquipeRepository extends MongoRepository<Equipe, UUID> {
	List<Equipe> findByProjetoId(UUID projetoId);
}
