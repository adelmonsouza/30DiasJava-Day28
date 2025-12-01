# Day 28/30 — Multi-tenancy Architecture

**#30DiasJava Challenge**

isolamento de dados e configurações por tenant

## 📋 Sobre

Este projeto faz parte do desafio #30DiasJava, onde construímos 30 microserviços production-ready em 30 dias.

## 🚀 Tecnologias

- Java 21
- Spring Boot 3.4.0
- PostgreSQL
- Flyway
- OpenAPI/Swagger
- Testcontainers

## 📖 Artigo

Leia o artigo completo: [Day 28/30 — Multi-tenancy Architecture](https://enouveau.io/blog/2025/11/28/Multi-tenancy-Architecture.html)

## 🏃 Como Executar

### Pré-requisitos

- Java 21
- Maven 3.9+
- PostgreSQL 16
- Docker (opcional, para Testcontainers)

### Configuração

1. Clone o repositório:
```bash
git clone https://github.com/adelmonsouza/30DiasJava-Day28.git
cd 30DiasJava-Day28
```

2. Configure o banco de dados:
```bash
# Criar database
createdb day28_db

# Ou via Docker
docker run -d --name postgres-day28 \
  -e POSTGRES_DB=day28_db \
  -e POSTGRES_USER=dev \
  -e POSTGRES_PASSWORD=dev \
  -p 5436:5432 \
  postgres:16
```

3. Execute a aplicação:
```bash
./mvnw spring-boot:run
```

4. Acesse:
- API: http://localhost:8080
- Swagger: http://localhost:8080/swagger-ui.html

## 🧪 Testes

```bash
./mvnw test
```

## 📚 Documentação

- [Artigo no Blog](https://enouveau.io/blog/2025/11/28/Multi-tenancy-Architecture.html)
- [Swagger UI](http://localhost:8080/swagger-ui.html)
- [API Docs](http://localhost:8080/api-docs)

## 🔗 Links

- [Blog #30DiasJava](https://enouveau.io/blog/)
- [Todos os Repositórios](https://github.com/adelmonsouza?tab=repositories&q=30DiasJava)

## 📝 Licença

Este projeto é parte do desafio #30DiasJava e é mantido para fins educacionais.

---

**#30DiasJava** | Construindo microserviços production-ready em 30 dias
