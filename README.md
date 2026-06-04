# VollMed API (Spring Boot)

API REST de uma clínica médica (VollMed), com autenticação via JWT, persistência em PostgreSQL, migrations com Flyway e documentação com Swagger/OpenAPI.

## Principais features

- Autenticação com Spring Security + JWT (`/auth/login`)
- CRUD de médicos (`/medicos`)
- CRUD de pacientes (`/pacientes`)
- Agendamento e cancelamento de consultas (`/consultas`)
- Migrations automáticas com Flyway (`src/main/resources/db/migration`)
- Swagger UI e OpenAPI 3 (`/swagger-ui.html`, `/v3/api-docs`)

## Tecnologias

- Java (definido no Maven como `java.version=25`)
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Spring Security
- PostgreSQL
- Flyway
- Bean Validation
- springdoc-openapi (Swagger UI)

## Pré-requisitos

- Java 25
- PostgreSQL (local ou via Docker)
- Maven (ou usar o Maven Wrapper do projeto)

## Configuração

As configurações principais estão em [application.properties](file:///c:/Users/DELL/Desktop/Alura/Carreira%20JAVA/2%C2%BA%20trilha%20-%20APIs%20seguras%20,%20microsservi%C3%A7os%20,%20CI.CD/Springboot%20-%20VollMed/src/main/resources/application.properties).

- Banco de dados:
  - `spring.datasource.url=jdbc:postgresql://localhost:5432/vollmed`
  - `spring.datasource.username=...`
  - `spring.datasource.password=...`
- JWT:
  - `JWT_SECRET` (variável de ambiente) é lida por `api.security.token.secret=${JWT_SECRET:12345678}`

Recomendação: não versionar credenciais reais no `application.properties`. Use variáveis de ambiente/secret manager.

### Exemplo de Postgres via Docker (opcional)

```bash
docker run --name vollmed-postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=vollmed -p 5432:5432 -d postgres:16
```

## Como rodar

No diretório do projeto:

```bash
./mvnw spring-boot:run
```

No Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

Por padrão, a aplicação sobe em:

- http://localhost:8080

## Documentação (Swagger)

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

## Autenticação (JWT)

O endpoint público é:

- `POST /auth/login`

Exemplo:

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"login\":\"seu-login\",\"senha\":\"sua-senha\"}"
```

Resposta esperada:

```json
{ "token": "eyJ..." }
```

Depois, use o token nas rotas protegidas:

```bash
curl http://localhost:8080/medicos \
  -H "Authorization: Bearer eyJ..."
```

### Usuários para login

O login usa a tabela `usuarios` (criada pelo Flyway em `V6__create-table-usuario.sql`) e o Spring Security autentica via `UserDetailsService`.

Para conseguir logar, é necessário ter um registro em `usuarios` com a senha armazenada em formato BCrypt (o encoder configurado é `BCryptPasswordEncoder`).

## Endpoints (resumo)

- `POST /auth/login` (público)
- `GET /medicos` (paginado)
- `POST /medicos` (cadastra lista de médicos)
- `GET /medicos/{id}`
- `PUT /medicos`
- `DELETE /medicos/{id}` (inativação lógica)
- `GET /pacientes` (paginado)
- `POST /pacientes` (cadastra lista de pacientes)
- `GET /pacientes/{id}`
- `PUT /pacientes`
- `DELETE /pacientes/{id}` (inativação lógica)
- `POST /consultas` (agendamento)
- `DELETE /consultas` (cancelamento)

### Paginação

Os parâmetros de paginação foram customizados em `application.properties`:

- página: `pagina`
- tamanho: `tamanho`
- ordenação: `ordem`

Exemplo:

```bash
curl "http://localhost:8080/medicos?pagina=0&tamanho=10&ordem=nome,asc" \
  -H "Authorization: Bearer eyJ..."
```

## Migrations (Flyway)

As migrations ficam em `src/main/resources/db/migration` e são executadas automaticamente no startup.

## Estrutura de pacotes

- `med.voll.api.controller`: endpoints REST
- `med.voll.api.dominio`: entidades JPA
- `med.voll.api.dto`: DTOs de entrada/saída
- `med.voll.api.repository`: repositórios Spring Data
- `med.voll.api.service`: regras de negócio
- `med.voll.api.security`: segurança/JWT e configuração do Swagger (security scheme)

