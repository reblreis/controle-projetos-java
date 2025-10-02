package com.deliverytech.delivery.infrastructure.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI customOpenApi() {
		return new OpenAPI()
				.servers(List.of(new Server().url("http://localhost:8081").description("Servidor Local"),
						new Server().url("https://api.minhaempresa.com").description("Servidor Produção")))
				.components(new Components())
				.info(new Info().title("API para Controle de Projetos")
						.description("API para gerenciar projetos, tarefas, equipes e sprints.\n\n"
								+ "Documentação interativa gerada automaticamente com Springdoc + Swagger UI.")
						.version("v1.0.0")
						.contact(new Contact().name("Regina Reis")
								.url("https://github.com/reblreis"))
						.license(new License().name("Apache 2.0").url("http://springdoc.org")))
				.addTagsItem(new Tag().name("Tarefas").description("Operações relacionadas às tarefas do projeto"))
				.addTagsItem(new Tag().name("Sprints").description("Gerenciamento de sprints"))
				.addTagsItem(new Tag().name("Projetos").description("Cadastro e listagem de projetos"))
				.addTagsItem(new Tag().name("Membros de Equipe")
						.description("Gerenciamento de membros vinculados às equipes"))
				.addTagsItem(new Tag().name("Equipes").description("Cadastro e gerenciamento de equipes"));
	}
}