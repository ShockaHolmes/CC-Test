from app.services.intent_service import classify_intent


def test_housing_intent():
    result = classify_intent("I need help with rent and finding an apartment")
    assert result.intent == "housing"
    assert result.suggested_route == "/housing"
