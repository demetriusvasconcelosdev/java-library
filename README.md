# Sistema de Livraria

Manage a library catalog and track loans by borrower.

## Run locally

Use Java 21 and Maven 3.9. Run `mvn spring-boot:run` on port 8080.

POST /books?title=Emma and GET /books. POST /books/{id}/loan?borrower=Alice to borrow. DELETE /books/{id}/loan to return. Records are kept in memory for this local demo.

## Project structure

Domain records and the application service have no Spring dependencies. Wiring creates the service once for the web adapters. The service currently stores data in process.

## Verification

Run `mvn package` with Java 21.

<!-- fluxo -->
## Empréstimo de livros

Cadastre Emma, empreste o exemplar para Ana e compare a lista de disponíveis antes e depois da devolução.

### Regras de negócio

- O título é obrigatório. O empréstimo exige leitor identificado e exemplar livre. Um empréstimo incompatível retorna 409.
- A lista omite livros emprestados. Devolver um exemplar sem empréstimo ativo retorna 404.

### Fluxo HTTP verificado

| Etapa | Ação | Requisição | HTTP |
| ---: | --- | --- | ---: |
| 1 | Cadastrar livro | `POST /books?title=Emma` | 200 |
| 2 | Emprestar exemplar | `POST /books/{id}/loan?borrower=Ana` | 200 |
| 3 | Consultar durante o empréstimo | `GET /books` | 200 |
| 4 | Devolver exemplar | `DELETE /books/{id}/loan` | 200 |
| 5 | Confirmar disponibilidade | `GET /books` | 200 |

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

**1. Swagger UI com as operações de empréstimo de livros**

![Swagger UI com as operações de empréstimo de livros](docs/fluxo/1.png)

**2. Cadastrar livro no Swagger UI**

![Cadastrar livro no Swagger UI](docs/fluxo/2.png)
<!-- /fluxo -->
