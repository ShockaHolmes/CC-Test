package org.communitycompass.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class ResidentIntake {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String city;
    private Integer age;
    private String housingStatus;
    private String incomeRange;
    private String employmentStatus;
    private Boolean transportationNeed;
    private Boolean foodNeed;
    private Boolean educationNeed;
    private Boolean wellnessNeed;
    private Boolean documentNeed;
    private Boolean safetyConcern;
    private Boolean youthTransition;
    private Instant createdAt = Instant.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getHousingStatus() { return housingStatus; }
    public void setHousingStatus(String housingStatus) { this.housingStatus = housingStatus; }
    public String getIncomeRange() { return incomeRange; }
    public void setIncomeRange(String incomeRange) { this.incomeRange = incomeRange; }
    public String getEmploymentStatus() { return employmentStatus; }
    public void setEmploymentStatus(String employmentStatus) { this.employmentStatus = employmentStatus; }
    public Boolean getTransportationNeed() { return transportationNeed; }
    public void setTransportationNeed(Boolean transportationNeed) { this.transportationNeed = transportationNeed; }
    public Boolean getFoodNeed() { return foodNeed; }
    public void setFoodNeed(Boolean foodNeed) { this.foodNeed = foodNeed; }
    public Boolean getEducationNeed() { return educationNeed; }
    public void setEducationNeed(Boolean educationNeed) { this.educationNeed = educationNeed; }
    public Boolean getWellnessNeed() { return wellnessNeed; }
    public void setWellnessNeed(Boolean wellnessNeed) { this.wellnessNeed = wellnessNeed; }
    public Boolean getDocumentNeed() { return documentNeed; }
    public void setDocumentNeed(Boolean documentNeed) { this.documentNeed = documentNeed; }
    public Boolean getSafetyConcern() { return safetyConcern; }
    public void setSafetyConcern(Boolean safetyConcern) { this.safetyConcern = safetyConcern; }
    public Boolean getYouthTransition() { return youthTransition; }
    public void setYouthTransition(Boolean youthTransition) { this.youthTransition = youthTransition; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
