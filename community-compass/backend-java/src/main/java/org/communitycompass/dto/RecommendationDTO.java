package org.communitycompass.dto;

public record RecommendationDTO(
        String title,
        String category,
        String reason,
        String nextAction
) {}
