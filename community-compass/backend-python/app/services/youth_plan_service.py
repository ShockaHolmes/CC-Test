from app.schemas import YouthPlanRequest, SupportPlanResponse, SupportPlanItem


def build_youth_plan(request: YouthPlanRequest) -> SupportPlanResponse:
    items: list[SupportPlanItem] = []
    risk_points = 0

    if "unstable" in request.housing_status.lower() or "homeless" in request.housing_status.lower():
        risk_points += 40
        items.append(SupportPlanItem(
            priority="High",
            category="Housing",
            recommendation="Start with emergency or transitional housing resources.",
            next_step="Review housing matches and contact a navigator.",
        ))

    if request.food_need:
        risk_points += 15
        items.append(SupportPlanItem(
            priority="High",
            category="Food access",
            recommendation="Connect with food pantry or emergency grocery resources.",
            next_step="Open food access recommendations.",
        ))

    if request.transportation_need:
        risk_points += 10
        items.append(SupportPlanItem(
            priority="Medium",
            category="Transportation",
            recommendation="Find transportation support for appointments, school, or work.",
            next_step="Review bus pass or ride support options.",
        ))

    if request.document_need:
        risk_points += 10
        items.append(SupportPlanItem(
            priority="Medium",
            category="ID and documents",
            recommendation="Gather key documents needed for housing, work, or school applications.",
            next_step="View ID and document support resources.",
        ))

    if request.safety_concern:
        risk_points += 25
        items.append(SupportPlanItem(
            priority="High",
            category="Safety",
            recommendation="Prioritize safety planning and connect with a trusted navigator or emergency support.",
            next_step="Contact a safety support provider or emergency service if immediate danger exists.",
        ))

    if not items:
        items.append(SupportPlanItem(
            priority="Medium",
            category="General support",
            recommendation="Start with a navigator review to build a personalized independence plan.",
            next_step="Schedule a navigator check-in.",
        ))

    risk_level = "High" if risk_points >= 60 else "Medium" if risk_points >= 25 else "Low"
    return SupportPlanResponse(
        plan_title="Youth Transition Support Plan",
        risk_level=risk_level,
        items=items,
        note="This plan is guidance only and should be reviewed by a trusted adult, navigator, or support professional.",
    )
