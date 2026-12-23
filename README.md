# Library Loans: microservices application

**Team:** Ahmed Ghorbel  
**Topic:** Library loans

## Architecture

    client -> gateway (8080) -> book-service (8081)
                             -> member-service (8083)
                             -> loan-service (8082) -> book-service, member-service (OpenFeign)

Each business service has its own in-memory H2 database.

| Service | Owner | Port | Main endpoints | Calls |
|---|---|---|---|---|
| gateway-service | Ahmed Ghorbel | 8080 | routes `/api/**` | all services |
| book-service | Ahmed Ghorbel | 8081 | `/api/books`, `/api/authors` | none |
| loan-service | Ahmed Ghorbel | 8082 | `/api/loans` | book-service, member-service |
| member-service | Ahmed Ghorbel | 8083 | `/api/members` | none |

## Run

Only Docker is required. From this folder:

    docker compose up --build

Wait for the four services to start, then use http://localhost:8080. Only the gateway is published.
Stop with `docker compose down` (the data is reset).

## Endpoints

| Method | URL | Description |
|---|---|---|
| GET, POST | `/api/authors` | list, create |
| GET, DELETE | `/api/authors/{id}` | read, delete |
| GET, POST | `/api/books` | list, create |
| GET, PUT, DELETE | `/api/books/{id}` | read, update, delete |
| GET, POST | `/api/members` | list, create |
| GET, PUT, DELETE | `/api/members/{id}` | read, update, delete |
| GET, POST | `/api/loans` | list, lend a book |
| GET, DELETE | `/api/loans/{id}` | read, return |

## Errors

Same JSON format everywhere: `{"status": 404, "message": "Book 99 not found", "errors": {}}`

- 400: invalid data
- 404: unknown id
- 409: book already on loan, email already used, author exists or still has books
- 503: book or member service is down (try `docker compose stop book-service`, then create a loan)

## Test

Import `library.postman_collection.json` into Postman and run the requests in order on a fresh start.
