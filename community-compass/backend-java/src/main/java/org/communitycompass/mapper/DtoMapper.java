package org.communitycompass.mapper;

import org.communitycompass.dto.*;
import org.communitycompass.model.CommunityResource;
import org.communitycompass.model.ResidentIntake;
import org.communitycompass.service.RiskService;
import java.util.List;

public class DtoMapper {
    private DtoMapper() {}

    public static ResidentPublicDTO toPublicResident(ResidentIntake intake, RiskService riskService) {
        return new ResidentPublicDTO(
                intake.getId(),
                intake.getFirstName(),
                intake.getCity(),
                intake.getHousingStatus(),
                riskService.level(intake)
        );
    }

    public static DashboardDTO toDashboard(ResidentIntake intake, RiskService riskService, List<RecommendationDTO> recommendations) {
        return new DashboardDTO(
                intake.getId(),
                intake.getFirstName(),
                intake.getCity(),
                intake.getHousingStatus(),
                riskService.level(intake),
                recommendations,
                List.of(
                        "Review your top housing matches.",
                        "Contact one recommended resource today.",
                        "Create a reminder for your next appointment or application deadline."
                )
        );
    }

    public static ResourceDTO toResourceDTO(CommunityResource resource) {
        return new ResourceDTO(
                resource.getId(),
                resource.getName(),
                resource.getCategory(),
                resource.getDescription(),
                resource.getPhone(),
                resource.getWebsite(),
                resource.getAddress(),
                resource.getVerifiedStatus()
        );
    }
}
