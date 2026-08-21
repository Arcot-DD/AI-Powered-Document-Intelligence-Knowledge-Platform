# AI-Powered Document Intelligence Knowledge Platform

This repository starts a Java backend for an enterprise document management and AI assistant platform. It is being built in small phases so each layer is understandable and testable.

## Phase 1: REST foundation

The current slice uses in-memory services and implements users, folders, and documents. It intentionally postpones PostgreSQL, authentication, file storage, and AI until the core Spring boundaries are working.

### API

All endpoints are prefixed with `/api`.

| Method | Endpoint | Purpose |
| --- | --- | --- |
| `POST` | `/api/users` | Create a user |
| `GET` | `/api/users` | List users |
| `GET` | `/api/users/{id}` | Get a user |
| `POST` | `/api/users/{userId}/folders` | Create a folder |
| `GET` | `/api/users/{userId}/folders` | List a user's folders |
| `DELETE` | `/api/users/{userId}/folders/{folderId}` | Delete an owned folder |
| `POST` | `/api/users/{userId}/documents` | Create a document record |
| `GET` | `/api/users/{userId}/documents` | List a user's documents |
| `GET` | `/api/users/{userId}/documents/{documentId}` | Get an owned document |
| `DELETE` | `/api/users/{userId}/documents/{documentId}` | Delete an owned document |

Example document request:

```json
{
	"name": "Employee_Policy.pdf",
	"content": "Annual leave is twenty days.",
	"folderId": null
}
```

## Run locally

Prerequisites: Java 21 and Maven 3.9+.

```bash
mvn spring-boot:run
```

Run tests with:

```bash
mvn test
```

## Roadmap

1. Replace in-memory maps with PostgreSQL and Spring Data JPA.
2. Add registration, login, refresh tokens, and Spring Security JWT protection.
3. Add React client and document upload storage.
4. Extract text, chunk documents, embed chunks, and search with pgvector.
5. Add Redis caching, Kafka document-processing events, admin metrics, Docker Compose, and Testcontainers.
