# Sistema de Livraria

Manage a library catalog and track loans by borrower.

## Run locally

Use Java 21 and Maven 3.9. Run `mvn spring-boot:run` on port 8080.

POST /books?title=Emma and GET /books. POST /books/{id}/loan?borrower=Alice to borrow. DELETE /books/{id}/loan to return. Records are kept in memory for this local demo.

## Project structure

Domain records and the application service have no Spring dependencies. Wiring creates the service once for the web adapters. The service currently stores data in process.

## Verification

Run `mvn package` with Java 21.
