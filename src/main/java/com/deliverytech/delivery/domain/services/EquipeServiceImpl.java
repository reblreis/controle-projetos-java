package com.deliverytech.delivery.domain.services;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverytech.delivery.domain.dtos.EquipeGetDto;
import com.deliverytech.delivery.domain.dtos.EquipePostDto;
import com.deliverytech.delivery.domain.interfaces.EquipeService;
import com.deliverytech.delivery.domain.models.Equipe;
import com.deliverytech.delivery.infrastructure.repositories.EquipeRepository;

@Service
public class EquipeServiceImpl implements EquipeService {

	@Autowired
	EquipeRepository equipeRepository;

	@Override
	public UUID criar(EquipePostDto dto) {

		Equipe equipe = new Equipe();
		equipe.setId(UUID.randomUUID());
		equipe.setNome(dto.getNome());
		equipe.setProjetoId(dto.getProjetoId());

		equipeRepository.save(equipe);

		return equipe.getId();

	}

	@Override
	public List<EquipeGetDto> consultar(UUID projetoId) {

		List<EquipeGetDto> result = new ArrayList<EquipeGetDto>();

		for (Equipe equipe : equipeRepository.findByProjetoId(projetoId)) {

			EquipeGetDto dto = new EquipeGetDto();
			dto.setId(equipe.getId());
			dto.setNome(equipe.getNome());
			dto.setProjetoId(equipe.getProjetoId());

			result.add(dto);
		}

		return result;
	}
}