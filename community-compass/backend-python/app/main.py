from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from .schemas import (
    IntentRequest,
    IntentResponse,
    ResourceValidationRequest,
    ValidationResult,
    YouthPlanRequest,
    SupportPlanResponse,
)
from .services.intent_service import classify_intent
from .services.validation_service import validate_resource
from .services.youth_plan_service import build_youth_plan

app = FastAPI(
    title="Community Compass AI/Data Service",
    description="FastAPI microservice for AI-ready routing, data validation, and support planning.",
    version="0.1.0",
)

app.add_middleware(
    CORSMiddleware,
    allow_origins=["http://localhost:5173"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)


@app.get("/")
def root() -> dict:
    return {"service": "Community Compass AI/Data Service", "status": "running"}


@app.post("/intent/classify", response_model=IntentResponse)
def classify(request: IntentRequest) -> IntentResponse:
    return classify_intent(request.message)


@app.post("/validate/resource", response_model=ValidationResult)
def validate_resource_record(request: ResourceValidationRequest) -> ValidationResult:
    return validate_resource(request)


@app.post("/support/youth-plan", response_model=SupportPlanResponse)
def youth_plan(request: YouthPlanRequest) -> SupportPlanResponse:
    return build_youth_plan(request)
