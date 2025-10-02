package com.deliverytech.delivery.domain.interfaces;

import java.util.List;
import java.util.UUID;

import com.deliverytech.delivery.domain.dtos.EquipeGetDto;
import com.deliverytech.delivery.domain.dtos.EquipePostDto;

public interface EquipeService {

	UUID criar(EquipePostDto dto);

	List<EquipeGetDto> consultar(UUID projetoId);
}