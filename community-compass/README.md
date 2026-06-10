# Community Compass

**Community Compass** is an AI-powered community guidance platform that helps residents find housing, resources, opportunities, and support through one trusted entry point.

It combines:

- Resident intake
- Housing eligibility matching
- Verified community resource discovery
- Personalized resident dashboard
- AI-assisted routing and support summaries
- Youth transition support planning
- Admin resource management
- Privacy-aware API responses using DTOs and Pydantic schemas

## Project Architecture

```text
React 18 + Vite + Tailwind Frontend
        |
        v
Java Spring Boot Backend API
        |
        v
PostgreSQL Database
        |
        v
Python FastAPI AI/Data Microservice
```

## Repository Structure

```text
community-compass/
├── frontend/              # React + Vite + Tailwind UI
├── backend-java/          # Java Spring Boot main backend API
├── backend-python/        # FastAPI AI/data validation microservice
├── data/                  # Synthetic demo data and seed files
├── docs/                  # Architecture, policies, API notes, demo script
├── docker-compose.yml     # Local Postgres + optional service wiring
├── .env.example           # Environment variable example
└── README.md
```

## MVP Features Included

This starter project includes working scaffold code for:

1. Resident intake form
2. Personalized resident dashboard
3. Housing eligibility profile
4. Housing match API
5. Community resource API
6. Recommendation API
7. AI intent classification service
8. Youth support plan generator
9. Data validation endpoint
10. Admin resource management starter
11. Sample synthetic data
12. Security and privacy project rules

## Tech Stack

### Frontend

- React 18
- Vite
- Tailwind CSS
- React Query
- React Router
- Leaflet-ready map page

### Main Backend

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- PostgreSQL
- Maven
- DTO privacy layer

### Python AI/Data Service

- Python 3.11+
- FastAPI
- Pydantic
- Uvicorn
- Simple rule-based intent classification starter
- Demo recommendation and validation endpoints

## Quick Start

### 1. Run Java Backend

The Java backend uses an in-memory H2 database by default, so you can run the demo without setting up PostgreSQL first.

```bash
cd backend-java
mvn spring-boot:run
```

Java backend default URL:

```text
http://localhost:8080
```

To use PostgreSQL instead, start Docker and set the datasource environment variables from `.env.example`:

```bash
docker compose up -d postgres
```

### 2. Run Python AI/Data Service

```bash
cd backend-python
python -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
uvicorn app.main:app --reload --port 8001
```

Python service default URL:

```text
http://localhost:8001
```

### 3. Run Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend default URL:

```text
http://localhost:5173
```

## Demo Flow

1. Open the landing page.
2. Complete resident intake.
3. View personalized dashboard.
4. View housing matches.
5. View resources.
6. Open admin page and add/edit resources.
7. Explain how AI service supports intent routing and support planning.

## Data Privacy Rule

Do not return full database entities directly to the frontend.

- Java backend uses DTOs.
- Python FastAPI service uses Pydantic schemas.
- Demo data must be fictional.
- Sensitive data should only be visible to authorized roles.

## One-Sentence Pitch

Community Compass is an AI-powered community guidance platform that combines housing navigation, civic information, resource discovery, volunteer support, and youth services into one personalized experience that helps residents move from uncertainty to action.
