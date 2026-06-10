package org.communitycompass.service;

import org.communitycompass.dto.RecommendationDTO;
import org.communitycompass.model.ResidentIntake;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class RecommendationService {
    public List<RecommendationDTO> recommend(ResidentIntake intake) {
        List<RecommendationDTO> recommendations = new ArrayList<>();

        if (contains(intake.getHousingStatus(), "unstable") || contains(intake.getHousingStatus(), "homeless")) {
            recommendations.add(new RecommendationDTO(
                    "Review housing matches",
                    "Housing",
                    "Your intake shows housing instability, so housing options should be reviewed first.",
                    "Open Housing Navigation"
            ));
        }
        if (Boolean.TRUE.equals(intake.getFoodNeed())) {
            recommendations.add(new RecommendationDTO(
                    "Connect with food access resources",
                    "Food access",
                    "You selected food access as a current need.",
                    "View food resources"
            ));
        }
        if (Boolean.TRUE.equals(intake.getTransportationNeed())) {
            recommendations.add(new RecommendationDTO(
                    "Find transportation support",
                    "Transportation",
                    "Transportation was selected as a barrier that may affect appointments, work, or housing visits.",
                    "View transportation resources"
            ));
        }
        if (Boolean.TRUE.equals(intake.getWellnessNeed())) {
            recommendations.add(new RecommendationDTO(
                    "Review wellness support",
                    "Health and wellness",
                    "Wellness support may help stabilize the next steps in your plan.",
                    "View wellness resources"
            ));
        }
        if (recommendations.isEmpty()) {
            recommendations.add(new RecommendationDTO(
                    "Explore nearby resources",
                    "General support",
                    "No urgent category was selected, so start with general community resources.",
                    "Open resource search"
            ));
        }
        return recommendations;
    }

    private boolean contains(String value, String target) {
        return value != null && value.toLowerCase().contains(target);
    }
}
