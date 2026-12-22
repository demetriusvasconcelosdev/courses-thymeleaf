# CRUD de Cursos com Thymeleaf

Manage course listings and enrollment availability through Thymeleaf forms.

## Run locally

Use Java 21 and Maven 3.9. Run `mvn spring-boot:run` on port 8080.

Open http://127.0.0.1:8080 to manage courses. POST /courses with {"name":"Java","category":"Backend","active":true}. GET /courses?search=java. PUT or DELETE /courses/{id}. Records are kept in memory for this local demo.

## Project structure

Domain records and the application service have no Spring dependencies. Wiring creates the service once for the web adapters. The service currently stores data in process.

## Verification

Run `mvn package` with Java 21.

<!-- fluxo -->
## Catálogo de cursos

Use o formulário para cadastrar React na categoria Web. O catálogo renderizado no servidor permite editar o curso, alterar sua disponibilidade e removê-lo.

### Regras de negócio

- Nome e categoria em branco são recusados. O identificador distingue a inclusão da edição.
- A busca da API compara o termo com nome e categoria sem diferenciar maiúsculas e minúsculas. A desativação preserva o registro.

### Fluxo HTTP verificado

| Etapa | Ação | Requisição | HTTP |
| ---: | --- | --- | ---: |
| 1 | Criar curso | `POST /courses` | 201 |
| 2 | Pesquisar cursos | `GET /courses?search=web` | 200 |
| 3 | Mostrar catálogo | `GET /` | 200 |
| 4 | Desativar curso | `PUT /courses/{id}` | 200 |
| 5 | Excluir curso | `DELETE /courses/{id}` | 200 |

### Swagger e exemplos

O [contrato OpenAPI](docs/fluxo/openapi.json) reúne as operações do exemplo e as respostas da execução local em `http://127.0.0.1:8080`.

<details>
<summary>Abrir o contrato no Swagger UI local</summary>

Na raiz do repositório, execute o comando abaixo e abra [o Swagger UI](http://127.0.0.1:8091). O contêiner serve a documentação. Inicie a aplicação separadamente para consultar as rotas. As chamadas pelo navegador dependem das permissões de origem da API.

```sh
docker run --rm -p 127.0.0.1:8091:8080 \
  -v "$PWD/docs/fluxo:/exemplos:ro" \
  -e SWAGGER_JSON=/exemplos/openapi.json swaggerapi/swagger-ui
```

</details>

**1. Formulário do catálogo**

![Formulário do catálogo](docs/fluxo/1.png)

**2. Curso criado com opções de edição**

![Curso criado com opções de edição](docs/fluxo/2.png)

**3. Swagger UI com as operações de catálogo de cursos**

![Swagger UI com as operações de catálogo de cursos](docs/fluxo/3.png)
<!-- /fluxo -->
