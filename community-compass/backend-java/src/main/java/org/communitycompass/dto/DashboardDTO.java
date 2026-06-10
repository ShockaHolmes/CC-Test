package org.communitycompass.dto;

import java.util.List;

public record DashboardDTO(
        Long id,
        String firstName,
        String city,
        String housingStatus,
        String riskLevel,
        List<RecommendationDTO> recommendations,
        List<String> nextSteps
) {}
