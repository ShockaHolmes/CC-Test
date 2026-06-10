# API Overview

## Java Backend

Base URL: `http://localhost:8080/api`

### Intake

`POST /api/intake`

Creates a resident intake record.

`GET /api/intake/{id}`

Returns privacy-filtered resident dashboard data.

### Resources

`GET /api/resources`

Returns active community resources.

`POST /api/resources`

Creates a new resource.

### Housing

`GET /api/housing`

Returns housing listings.

`GET /api/housing/matches/{residentId}`

Returns personalized housing matches.

### Recommendations

`GET /api/recommendations/{residentId}`

Returns personalized recommendations.

### Dashboard

`GET /api/dashboard/{residentId}`

Returns resident dashboard summary.

## Python AI/Data Service

Base URL: `http://localhost:8001`

### Intent Classification

`POST /intent/classify`

### Data Validation

`POST /validate/resource`

### Youth Plan

`POST /support/youth-plan`
