# Architecture

```text
[Resident / Navigator / Admin]
          |
          v
[React Frontend]
          |
          v
[Java Spring Boot API]
          |
          v
[PostgreSQL / Supabase]
          |
          v
[Python FastAPI AI/Data Service]
```

## Frontend Responsibilities

- Resident intake
- Resident dashboard
- Housing map
- Resource search
- Admin resource management

## Java Backend Responsibilities

- Main REST APIs
- PostgreSQL persistence
- DTO privacy layer
- Housing matching endpoint
- Resource API
- Dashboard API

## Python Service Responsibilities

- Intent classification
- Data validation
- AI-ready intake support
- Youth transition support plan generation
- Recommendation prototype logic

## Privacy Boundary

The frontend should receive only DTOs and response schemas, never raw database entities.
