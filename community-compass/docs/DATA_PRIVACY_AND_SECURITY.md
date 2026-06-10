# Data Privacy and Security Rules

## Purpose

Community Compass may collect sensitive resident information. The project must protect user privacy by limiting what data is stored, shown, returned through APIs, and used in demos.

## 1. Use DTOs or Response Schemas

The project must not return full database records directly to the frontend.

### Java Rule

Use DTOs such as:

- `ResidentPublicDTO`
- `ResidentDashboardDTO`
- `ResourceResponseDTO`
- `HousingMatchDTO`
- `RecommendationDTO`

### Python Rule

Use Pydantic schemas such as:

- `IntentRequest`
- `IntentResponse`
- `ValidationResult`
- `SupportPlanResponse`

## 2. Do Not Expose Sensitive Fields by Default

Sensitive fields include full address, phone number, email, income details, safety concerns, health notes, youth transition details, uploaded documents, internal notes, and admin-only status fields.

## 3. Use Role-Based Access

Roles should include Resident, Navigator, Volunteer, and Admin.

Residents should only see their own information. Volunteers should only see what is needed to complete a support request. Admins manage resources and system data.

## 4. Use Synthetic Demo Data

All demo residents must be fictional.

## 5. Protect Secrets

Never commit `.env` files, API keys, database passwords, Supabase service keys, or private tokens.

## 6. Project Rule

A feature is not complete until the team confirms it does not expose unnecessary personal or sensitive information.
