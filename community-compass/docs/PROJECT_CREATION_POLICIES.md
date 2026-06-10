# Community Compass Project Creation Policies

## 1. Project Purpose Policy

Community Compass is an AI-powered community guidance platform that helps residents find housing, resources, opportunities, and support through one trusted entry point.

Every feature, task, and technical decision should support the goal of helping residents move from uncertainty to action by connecting them to the right resources at the right time.

## 2. MVP Creation Policy

The first version should focus on a working MVP.

### MVP Features

- Resident intake form
- Personalized resident dashboard
- Housing eligibility profile
- Housing matching
- Community resource database
- Resource recommendations
- Interactive housing map
- Admin resource management
- Basic user roles
- Synthetic demo data
- Final demo flow

### Stretch Goals

- Advanced AI-guided intake
- Mood check-ins
- Volunteer network
- Weekly civic updates
- Why It Matters policy briefings
- Multilingual support
- Progressive Web App features
- Full caseworker workflow

## 3. Project Setup Policy

The repository should include `frontend/`, `backend-java/`, `backend-python/`, `data/`, `docs/`, `README.md`, and `.gitignore`.

## 4. GitHub Workflow Policy

Use branches like `feature/intake-form`, `feature/housing-map`, `feature/resource-api`, `fix/setup-error`, and `docs/readme`.

Before merging, code should run locally, explain what changed, and avoid breaking the main branch.

## 5. Data Privacy Policy

Do not use real personal data. Use fictional demo data only.

Java Spring Boot should use DTOs. Python FastAPI should use Pydantic schemas.

## 6. Done Policy

A card is Done only when it has been built, tested, reviewed if possible, and documented enough for the team to run or explain it.
