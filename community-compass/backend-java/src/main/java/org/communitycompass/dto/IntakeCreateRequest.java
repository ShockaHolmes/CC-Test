package org.communitycompass.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class IntakeCreateRequest {
    @NotBlank
    public String firstName;
    public String lastName;
    @NotBlank
    public String city;
    @NotNull
    public Integer age;
    public String housingStatus;
    public String incomeRange;
    public String employmentStatus;
    public Boolean transportationNeed;
    public Boolean foodNeed;
    public Boolean educationNeed;
    public Boolean wellnessNeed;
    public Boolean documentNeed;
    public Boolean safetyConcern;
    public Boolean youthTransition;
}
