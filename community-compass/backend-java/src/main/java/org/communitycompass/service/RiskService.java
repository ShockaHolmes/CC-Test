package org.communitycompass.service;

import org.communitycompass.model.ResidentIntake;
import org.springframework.stereotype.Service;

@Service
public class RiskService {
    public int score(ResidentIntake intake) {
        int score = 0;
        if (contains(intake.getHousingStatus(), "unstable") || contains(intake.getHousingStatus(), "homeless")) score += 35;
        if (Boolean.TRUE.equals(intake.getFoodNeed())) score += 15;
        if (Boolean.TRUE.equals(intake.getTransportationNeed())) score += 10;
        if (Boolean.TRUE.equals(intake.getWellnessNeed())) score += 10;
        if (Boolean.TRUE.equals(intake.getDocumentNeed())) score += 10;
        if (Boolean.TRUE.equals(intake.getSafetyConcern())) score += 20;
        if (Boolean.TRUE.equals(intake.getYouthTransition())) score += 10;
        return Math.min(score, 100);
    }

    public String level(ResidentIntake intake) {
        int score = score(intake);
        if (score >= 70) return "High";
        if (score >= 35) return "Medium";
        return "Low";
    }

    private boolean contains(String value, String target) {
        return value != null && value.toLowerCase().contains(target);
    }
}
