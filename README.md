# 📡 PulseWatch

> Plataforma de monitoramento de saúde de APIs e microsserviços — API REST construída com Spring Boot e SQL Server.

PulseWatch verifica periodicamente a disponibilidade e a performance dos seus serviços, detecta incidentes automaticamente e te avisa em tempo real antes que o problema chegue ao cliente.

---

## 🛠️ Stack utilizada

- **Java 21** (LTS)
- **Spring Boot 3.4** — Framework web
- **Spring Data JPA** (Hibernate) — ORM
- **SQL Server** — Banco de dados
- **Lombok** — Redução de boilerplate
- **SpringDoc OpenAPI** — Documentação automática (Swagger UI)
- **Maven** — Build e gerenciamento de dependências

---

## 🚀 Como rodar o projeto localmente

### Pré-requisitos

- **Java 21** instalado (`java -version`)
- **SQL Server** rodando localmente na porta 1433
- Um banco de dados chamado `pulsewatch` criado no SQL Server

### Passo a passo

```bash
# 1. Clone o repositório
git clone https://github.com/rfaelxs/pulsewatch.git
cd pulsewatch

# 2. Configure o banco de dados
# Edite src/main/resources/application.properties com as credenciais do seu SQL Server

# 3. Compile o projeto
./mvnw clean install

# 4. Rode a aplicação
./mvnw spring-boot:run

# 5. Acesse a documentação da API
# http://localhost:8080/swagger-ui
```

---

## 📋 Endpoints da API

### Services

| Método   | Endpoint              | Descrição                    |
|----------|-----------------------|------------------------------|
| `GET`    | `/api/services`       | Listar todos os serviços     |
| `GET`    | `/api/services/{id}`  | Buscar serviço por ID        |
| `POST`   | `/api/services`       | Criar novo serviço           |
| `PUT`    | `/api/services/{id}`  | Atualizar serviço            |
| `DELETE` | `/api/services/{id}`  | Remover serviço              |

#### Filtros disponíveis em `GET /api/services`:
- `?ativo=true` — Filtra por serviços ativos/inativos
- `?nome=meu-servico` — Busca por nome (case-insensitive)

### Pings

| Método | Endpoint                            | Descrição                        |
|--------|-------------------------------------|----------------------------------|
| `GET`  | `/api/services/{serviceId}/pings`   | Listar pings de um serviço       |
| `GET`  | `/api/pings/{id}`                   | Buscar ping por ID               |

#### Filtros disponíveis em `GET /api/services/{id}/pings`:
- `?inicio=2024-01-01T00:00:00&fim=2024-01-31T23:59:59` — Filtra por período

---

## 📁 Estrutura do projeto

```
src/main/java/com/pulsewatch/
├── PulseWatchApplication.java          # Entry point
├── config/
│   └── OpenApiConfig.java              # Configuração Swagger/OpenAPI
├── model/
│   ├── Service.java                    # Entidade JPA — serviço monitorado
│   └── Ping.java                       # Entidade JPA — resultado de checagem
├── repository/
│   ├── ServiceRepository.java          # Spring Data JPA repository
│   └── PingRepository.java
├── service/
│   ├── ServiceService.java             # Lógica de negócio
│   └── PingService.java
├── controller/
│   ├── ServiceController.java          # REST endpoints
│   └── PingController.java
├── dto/
│   ├── ServiceRequestDTO.java          # DTO de entrada com validações
│   ├── ServiceResponseDTO.java         # DTO de saída
│   ├── PingResponseDTO.java
│   └── ErrorResponseDTO.java           # Formato padronizado de erros
└── exception/
    ├── ResourceNotFoundException.java  # Exceção 404
    └── GlobalExceptionHandler.java     # Handler global de exceções
```

---

## 🗺️ Roadmap

- [x] Setup do projeto Spring Boot + SQL Server
- [x] Entidades JPA (Service, Ping)
- [x] API REST com CRUD de serviços
- [x] Documentação Swagger/OpenAPI
- [ ] Ping engine — checagem HTTP automática via Scheduler
- [ ] Detecção automática de incidentes
- [ ] Notificações via E-mail e Telegram
- [ ] Notificações via WhatsApp
- [ ] Página pública de status
- [ ] Exportação de relatórios de uptime em PDF

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.