package com.deliverytech.delivery.domain.interfaces;

import java.util.List;
import java.util.UUID;

import com.deliverytech.delivery.domain.dtos.ProjetoGetDto;
import com.deliverytech.delivery.domain.dtos.ProjetoPostDto;

public interface ProjetoService {

	UUID criar(ProjetoPostDto dto);

	List<ProjetoGetDto> consultar();

}
