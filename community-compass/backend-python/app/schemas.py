from pydantic import BaseModel, Field, HttpUrl
from typing import Optional, List


class IntentRequest(BaseModel):
    message: str = Field(min_length=2, max_length=2000)


class IntentResponse(BaseModel):
    intent: str
    confidence: float
    suggested_route: str
    explanation: str


class ResourceValidationRequest(BaseModel):
    name: str
    category: str
    description: Optional[str] = None
    phone: Optional[str] = None
    website: Optional[str] = None
    email: Optional[str] = None
    address: Optional[str] = None


class ValidationIssue(BaseModel):
    field: str
    message: str


class ValidationResult(BaseModel):
    valid: bool
    issues: List[ValidationIssue]


class YouthPlanRequest(BaseModel):
    age: int
    housing_status: str
    employment_status: Optional[str] = None
    education_status: Optional[str] = None
    transportation_need: bool = False
    food_need: bool = False
    document_need: bool = False
    safety_concern: bool = False


class SupportPlanItem(BaseModel):
    priority: str
    category: str
    recommendation: str
    next_step: str


class SupportPlanResponse(BaseModel):
    plan_title: str
    risk_level: str
    items: List[SupportPlanItem]
    note: str
