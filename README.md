# Multi-Tenant Cost Tracker API

A Spring Boot backend service to track daily cloud costs for multiple tenants with strict tenant isolation.  
Each tenant can have multiple teams, and each team can submit daily cost records.

---

## Tech Stack

- Java 21  
- Spring Boot 3.5.x  
- Spring Data JPA (Hibernate)  
- PostgreSQL  
- Gradle (Kotlin DSL, via Wrapper)  
- Docker & Docker Compose  

---

## How to Run

### Prerequisites
- Docker
- Docker Compose

### Start the application
```bash
docker compose up --build
```
###After startup, the API will be available at:
```http://localhost:8080```
## Tenant Scoping Enforcement

Tenant isolation is enforced server-side using a servlet filter and request-scoped context.

- A custom `TenantFilter` intercepts all incoming requests
- The `X-Tenant-Id` header is validated and stored in a `ThreadLocal` context
- All service and repository queries retrieve the tenant ID from this context
- Database queries are scoped using tenant-specific conditions
- Requests without a valid tenant header are rejected before reaching controllers

This design ensures strict isolation and prevents cross-tenant data access even if incorrect IDs are provided by the client.


## Validation & Error Handling

- **400 Bad Request** → Missing or invalid `X-Tenant-Id` header, invalid input  
- **404 Not Found** → Resource not found within tenant scope  
- **409 Conflict** → Duplicate entries (team name, daily cost per team)  
- Errors are returned in a consistent JSON format  

---

## Key Design Decisions

- Tenant isolation enforced via a servlet filter (not client trust)  
- DTOs used for request and response boundaries  
- Database-level unique constraints for data integrity  
- `BigDecimal` used for monetary values to avoid precision loss  
- UUIDs used for entity identifiers  

---

## Assumptions & Trade-offs

- Authentication and authorization are out of scope  
- No pagination implemented to keep the solution simple  
- Hibernate auto-DDL used instead of database migrations  
- Reporting endpoints return aggregated data only  

---

## Improvements with More Time

- Add Flyway or Liquibase for versioned database migrations  
- Introduce authentication and role-based authorization  
- Add pagination and sorting for list endpoints  
- Improve reporting responses using dedicated DTOs  
- Add automated unit and integration tests  
- Add global exception handling with standardized error responses  
- Introduce caching for frequently requested reports  



## API Examples (bash / curl)

### Create Tenant
```bash
curl -X POST http://localhost:8080/tenants \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Acme Corp"
  }' 

```
###Create Team
```
curl -X POST http://localhost:8080/teams \
  -H "Content-Type: application/json" \
  -H "X-Tenant-Id: <tenant-id>" \
  -d '{
    "name": "Platform Team"
  }'

```
###List Teams
```
curl -X GET http://localhost:8080/teams \
  -H "X-Tenant-Id: <tenant-id>"
```

###Submit Cost Record
```
curl -X POST http://localhost:8080/cost-records \
  -H "Content-Type: application/json" \
  -H "X-Tenant-Id: <tenant-id>" \
  -d '{
    "teamId": "<team-id>",
    "date": "2025-01-01",
    "costAmount": 123.45
  }'
```

###List Cost Records (Date Range)
```
curl -X GET "http://localhost:8080/cost-records?from=2025-01-01&to=2025-01-31" \
  -H "X-Tenant-Id: <tenant-id>"
```

###Get Total Cost Report
```
curl -X GET "http://localhost:8080/reports/total?from=2025-01-01&to=2025-01-31" \
  -H "X-Tenant-Id: <tenant-id>"
```

###Get Cost Breakdown by Team
```
curl -X GET "http://localhost:8080/reports/by-team?from=2025-01-01&to=2025-01-31" \
  -H "X-Tenant-Id: <tenant-id>"
```

