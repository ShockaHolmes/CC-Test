package org.communitycompass.dto;

public record HousingMatchDTO(
        Long id,
        String name,
        String address,
        String city,
        String eligibilityType,
        String contactPhone,
        String website,
        Double latitude,
        Double longitude,
        String matchReason
) {}
