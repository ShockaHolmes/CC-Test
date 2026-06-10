from app.schemas import IntentResponse

KEYWORDS = {
    "housing": ["housing", "rent", "apartment", "eviction", "homeless", "shelter", "voucher"],
    "food_access": ["food", "meal", "groceries", "pantry", "hungry"],
    "transportation": ["transportation", "bus", "ride", "transit", "car", "train"],
    "employment": ["job", "work", "career", "resume", "interview", "employment"],
    "education": ["school", "class", "ged", "college", "training", "education"],
    "wellness": ["health", "mental", "wellness", "stress", "counseling", "therapy"],
    "documents": ["id", "document", "birth certificate", "license", "social security"],
    "safety": ["safe", "safety", "violence", "danger", "abuse"],
    "youth_services": ["youth", "foster", "aging out", "young adult", "transition"],
    "civic_updates": ["policy", "deadline", "government", "update", "benefit", "news"],
}

ROUTES = {
    "housing": "/housing",
    "food_access": "/resources?category=Food%20access",
    "transportation": "/resources?category=Transportation",
    "employment": "/resources?category=Employment",
    "education": "/resources?category=Education",
    "wellness": "/resources?category=Health%20and%20wellness",
    "documents": "/resources?category=ID%20and%20documents",
    "safety": "/resources?category=Safety",
    "youth_services": "/dashboard",
    "civic_updates": "/updates",
    "general": "/resources",
}


def classify_intent(message: str) -> IntentResponse:
    text = message.lower()
    scores = {intent: sum(1 for word in words if word in text) for intent, words in KEYWORDS.items()}
    best_intent, best_score = max(scores.items(), key=lambda item: item[1])

    if best_score == 0:
        return IntentResponse(
            intent="general",
            confidence=0.45,
            suggested_route=ROUTES["general"],
            explanation="I could not identify one specific need, so I would start with the resource search page.",
        )

    confidence = min(0.95, 0.55 + (best_score * 0.15))
    return IntentResponse(
        intent=best_intent,
        confidence=confidence,
        suggested_route=ROUTES[best_intent],
        explanation=f"The message appears related to {best_intent.replace('_', ' ')} based on the words provided.",
    )
