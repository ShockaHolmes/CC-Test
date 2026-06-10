package org.communitycompass.dto;

public record ResourceDTO(
        Long id,
        String name,
        String category,
        String description,
        String phone,
        String website,
        String address,
        String verifiedStatus
) {}
