# Microservices Architecture

Aplicação de demonstração de arquitetura de microserviços utilizando **Spring Boot** e **Spring Cloud**.

## 📋 Visão Geral

Este projeto implementa um sistema de gerenciamento de tarefas distribuído em microserviços, com configuração centralizada e service discovery.

### Serviços

| Serviço | Porta | Descrição |
|---------|-------|-----------|
| **service-main** | 8888 | Config Server + Eureka Server |
| **service-tasks** | 8081 | API de gerenciamento de tarefas |
| **service-notification** | 8082 | Serviço de envio de notificações |

## 🛠️ Tecnologias

- Java 21
- Spring Boot 4.0.2
- Spring Cloud 2025.1.0
- Spring Cloud Config Server
- Netflix Eureka
- Docker & Docker Compose
- JPA/Hibernate

## 🚀 Como Executar

### Com Docker Compose (recomendado)

```bash
docker-compose up --build
```

### Manualmente

1. Inicie o **service-main** primeiro (Config Server + Eureka):
```bash
cd service.main
./mvnw spring-boot:run
```

2. Inicie os demais serviços:
```bash
cd service.notification && ./mvnw spring-boot:run
cd service.tasks && ./mvnw spring-boot:run
```

## 📡 API Endpoints

### Tasks Service (`:8081`)

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/tasks` | Criar nova tarefa |

**Exemplo de requisição:**
```json
{
  "title": "Minha tarefa",
  "email": "usuario@email.com",
  "dueDate": "2026-03-01T10:00:00",
  "notified": false
}
```

### Notification Service (`:8082`)

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/notification` | Enviar notificação |

## 🏗️ Arquitetura

```
┌─────────────────┐
│  service-main   │
│  (Config+Eureka)│
└────────┬────────┘
         │
    ┌────┴────┐
    │         │
┌───▼───┐ ┌───▼────────┐
│ tasks │ │notification│
└───────┘ └────────────┘
```

## 📁 Estrutura do Projeto

```
microservices/
├── config-server/          # Arquivos de configuração centralizados
├── service.main/           # Config Server + Eureka Server
├── service.notification/   # Serviço de notificações
├── service.tasks/          # Serviço de tarefas
└── docker-compose.yml
```

## 📝 Licença

Este projeto é apenas para fins de demonstração e estudo.
