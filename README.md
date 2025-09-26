# 🚀 Controle de Projetos  

[![Java](https://img.shields.io/badge/Java-17-orange?logo=java&logoColor=white)](https://www.oracle.com/java/)  
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3-green?logo=springboot)](https://spring.io/projects/spring-boot)  
[![MongoDB](https://img.shields.io/badge/MongoDB-NoSQL-brightgreen?logo=mongodb)](https://www.mongodb.com/)  
[![React](https://img.shields.io/badge/React-18-blue?logo=react)](https://react.dev/)  
[![Next.js](https://img.shields.io/badge/Next.js-14-black?logo=next.js)](https://nextjs.org/)  

---

## 📖 Sumário  

1. [Sobre o Projeto](#-sobre-o-projeto)  
2. [Funcionalidades](#-funcionalidades)  
3. [Arquitetura](#-arquitetura)  
4. [Tecnologias](#-tecnologias)  
5. [Estrutura de Pastas](#-estrutura-de-pastas)  
6. [Como Executar](#-como-executar)  
7. [Padrões e Boas Práticas](#-padrões-e-boas-práticas)  
8. [Futuras Implementações](#-futuras-implementações)  
9. [Autoria](#-autoria)  

---

## 📌 Sobre o Projeto  

O **Controle de Projetos** é uma aplicação desenvolvida em **Java (Spring Boot)** com **MongoDB (NoSQL)** e frontend em **React/Next.js**.  
O objetivo é gerenciar **projetos, equipes, papéis, sprints e tarefas**, aplicando **DDD – Domain Driven Design** e arquitetura limpa.  

---

## ⚡ Funcionalidades  

- 📂 **Projetos**: criar, editar, listar e remover projetos.  
- 👥 **Equipes**: cadastro de equipes e membros.  
- 🧑‍💼 **Papéis**: definição de papéis dos membros da equipe.  
- 📅 **Sprints**: criação, atualização e encerramento de sprints.  
- ✅ **Tarefas**: gerenciamento de demandas dentro das sprints (status, responsável, prazo).  

---

## 🏗️ Arquitetura  

A aplicação segue **Domain Driven Design (DDD)**, com separação clara entre **camadas**:

- **Controllers (API REST)** → recebem as requisições.  
- **DTOs (Data Transfer Objects)** → transportam dados entre camadas.  
- **Interfaces e Services** → regras de negócio.  
- **Repositories** → abstração de acesso ao MongoDB.  
- **Models (Domínio)** → entidades com Lombok no padrão JavaBean.  

---

## 🛠️ Tecnologias

**Backend**

☕ Java 17+
🌱 Spring Boot 3
📦 Spring Data MongoDB
🧩 Lombok
📡 API REST

**Frontend**

⚛️ React 18
⏭️ Next.js 14

**Banco de Dados**

🍃 MongoDB (NoSQL)

---

## 📂 Estrutura de Pastas

com.deliverytech.delivery
 ├── application.controllers   # Controllers REST
 │   ├── EquipeController.java
 │   ├── MembroEquipeController.java
 │   ├── ProjetoController.java
 │   ├── SprintController.java
 │   └── TarefaController.java
 │
 ├── domain.dtos              # DTOs
 │   └── ProjetoPostDto.java
 │
 ├── domain.interfaces        # Interfaces de serviços
 │   ├── EquipeService.java
 │   ├── MembroEquipeService.java
 │   ├── ProjetoService.java
 │   ├── SprintService.java
 │   └── TarefaService.java
 │
 ├── domain.models            # Modelos de domínio (Lombok/JavaBean)
 │   ├── Equipe.java
 │   ├── MembroEquipe.java
 │   ├── Projeto.java
 │   ├── Sprint.java
 │   └── Tarefa.java
 │
 ├── domain.services          # Implementações dos serviços
 │   ├── EquipeServiceImpl.java
 │   ├── MembroEquipeServiceImpl.java
 │   ├── ProjetoServiceImpl.java
 │   ├── SprintServiceImpl.java
 │   └── TarefaServiceImpl.java
 │
 ├── infrastructure.config    # Configurações gerais
	 └── SwaggerConfig.java
 │
 └── infrastructure.repositories # Repositórios MongoDB
     ├── EquipeRepository.java
     ├── MembroEquipeRepository.java
     ├── ProjetoRepository.java
     ├── SprintRepository.java
     └── TarefaRepository.java

---

## ▶️ Como Executar

**🔹 Pré-requisitos**

Java 17+
Maven
MongoDB (local ou na nuvem)
Node.js + npm ou yarn

**🔹 Passos**

**1. Clonar o repositório**
git clone https://github.com/seu-usuario/controle-projetos.git
cd controle-projetos

**2. Rodar o Backend**

cd backend
mvn spring-boot:run

API disponível em: http://localhost:8081

**3. Rodar o Frontend**

cd frontend
npm install
npm run dev

Frontend disponível em: http://localhost:3000

---

## 📖 Padrões e Boas Práticas

✔️ **DDD – Domain Driven Design** aplicado
✔️ Camadas bem definidas (**Controllers, Services, Repositories, DTOs, Models**)
✔️ Uso de **Interfaces + Impl** para serviços
✔️ **DTOs** para comunicação entre camadas
✔️ **Lombok** para manter entidades simples (JavaBeans)
✔️ Banco **NoSQL (MongoDB)** para flexibilidade

---

## 📌 Futuras Implementações

📊 Dashboard com gráficos de desempenho
🔒 Autenticação e autorização via JWT
📨 Notificações (e-mail / Slack)
📱 Versão mobile-friendly

---

## 👩‍💻 Autoria

Projeto desenvolvido pela desenvolvedora **Regina Reis** ✨.
