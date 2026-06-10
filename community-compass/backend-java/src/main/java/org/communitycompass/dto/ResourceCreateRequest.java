package org.communitycompass.dto;

import jakarta.validation.constraints.NotBlank;

public class ResourceCreateRequest {
    @NotBlank
    public String name;
    @NotBlank
    public String category;
    public String description;
    public String phone;
    public String website;
    public String email;
    public String address;
    public String verifiedStatus;
}
