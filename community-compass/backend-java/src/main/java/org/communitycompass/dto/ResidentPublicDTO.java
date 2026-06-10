package org.communitycompass.dto;

public record ResidentPublicDTO(
        Long id,
        String firstName,
        String city,
        String housingStatus,
        String riskLevel
) {}
