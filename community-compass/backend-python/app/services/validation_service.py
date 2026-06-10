from app.schemas import ResourceValidationRequest, ValidationResult, ValidationIssue

ALLOWED_CATEGORIES = {
    "Housing",
    "Food access",
    "Employment",
    "Education",
    "Transportation",
    "Health and wellness",
    "Clothing and essentials",
    "ID and documents",
    "Safety",
    "Youth services",
    "Financial literacy",
    "Legal aid",
    "Community updates",
}


def validate_resource(record: ResourceValidationRequest) -> ValidationResult:
    issues: list[ValidationIssue] = []

    if not record.name.strip():
        issues.append(ValidationIssue(field="name", message="Resource name is required."))

    if record.category not in ALLOWED_CATEGORIES:
        issues.append(ValidationIssue(field="category", message="Category should match the approved category list."))

    if record.website and not record.website.startswith(("http://", "https://")):
        issues.append(ValidationIssue(field="website", message="Website should start with http:// or https://."))

    if not record.phone and not record.website and not record.email:
        issues.append(ValidationIssue(field="contact", message="At least one contact method is recommended."))

    return ValidationResult(valid=len(issues) == 0, issues=issues)
