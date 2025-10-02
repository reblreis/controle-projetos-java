package com.deliverytech.delivery.application.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deliverytech.delivery.domain.dtos.ProjetoGetDto;
import com.deliverytech.delivery.domain.dtos.ProjetoPostDto;
import com.deliverytech.delivery.domain.interfaces.ProjetoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/projeto")
@Tag(name = "Projetos", description = "Endpoints para gerenciamento de projetos")
public class ProjetoController {

	@Autowired
	ProjetoService projetoService;

	@PostMapping
	@Operation(summary = "Criar um novo projeto", description = "Cria e registra um novo projeto no sistema", responses = {
			@ApiResponse(responseCode = "201", description = "Projeto criado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UUID.class))),
			@ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content) })
	public UUID post(
			@Parameter(description = "Dados necessários para criar um projeto", required = true) @RequestBody @Valid ProjetoPostDto dto) {
		return projetoService.criar(dto);
	}

	@GetMapping
	@Operation(summary = "Listar projetos", description = "Retorna todos os projetos cadastrados", responses = {
			@ApiResponse(responseCode = "200", description = "Lista de projetos retornada com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProjetoGetDto.class))) })
	public List<ProjetoGetDto> get() {
		return projetoService.consultar();
	}
}