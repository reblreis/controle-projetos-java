package com.deliverytech.delivery.domain.interfaces;

import java.util.UUID;

import com.deliverytech.delivery.domain.dtos.ProjetoPostDto;

public interface ProjetoService {

	UUID criar(ProjetoPostDto dto);

}
