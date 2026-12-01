# Sistema Web Granja (SWG) — API Back-end

API RESTful desenvolvida em **Java 21** e **Spring Boot** para gerenciamento de fornecedores, autenticação baseada em tokens JWT e catálogo de produtos avícolas do Sistema Web Granja (SWG).

## Arquitetura do Projeto

O projeto segue uma arquitetura em camadas para separação de responsabilidades:
- `controller`: Exposição dos endpoints REST (`/api/auth`, `/api/fornecedor`, `/api/produto`).
- `service`: Regras de negócio, validações de domínio e controle transacional.
- `repository`: Interfaces Spring Data JPA para persistência no PostgreSQL.
- `models`: Entidades relacionais (`Fornecedor`, `Produto`, `Token`) com auditoria temporal.
- `dtos`: Objetos de transferência de dados com validações Jakarta Bean Validation.
- `security`: Configuração do Spring Security, filtros de autenticação JWT e hash de senhas (BCrypt).
- `exceptions`: Tratamento centralizado de exceções HTTP (`RestExceptionHandler`).

## Tecnologias Utilizadas
- Java 21 & Spring Boot 3
- Spring Security & JJWT (JSON Web Token)
- Spring Data JPA / Hibernate
- PostgreSQL
- Swagger / OpenAPI 3 (`springdoc-openapi`)
- Docker & Render (Deploy em nuvem)

## Configuração do Ambiente e Execução Local

1. **Pré-requisitos:** JDK 21, Maven 3.9+ e PostgreSQL 15+.
2. **Banco de Dados:** Crie um banco de dados PostgreSQL (ex.: `swg_db`).
3. **Variáveis de Ambiente:** Configure as propriedades em `src/main/resources/application.properties` ou via variáveis de ambiente:
   - `SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/swg_db`
   - `SPRING_DATASOURCE_USERNAME=seu_usuario`
   - `SPRING_DATASOURCE_PASSWORD=sua_senha`
   - `JWT_SECRET=sua_chave_secreta_base64`
   - `ADMIN_EMAIL=admin@admin.com`
   - `ADMIN_PASSWORD=senha_admin`
4. **Executar a aplicação:**
   ```bash
   ./mvnw spring-boot:run
