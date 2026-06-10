package org.communitycompass.model;

import jakarta.persistence.*;

@Entity
public class HousingListing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;
    private String city;
    private String eligibilityType;
    private String incomeRequirement;
    private String contactPhone;
    private String website;
    private Double latitude;
    private Double longitude;
    private boolean active = true;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getEligibilityType() { return eligibilityType; }
    public void setEligibilityType(String eligibilityType) { this.eligibilityType = eligibilityType; }
    public String getIncomeRequirement() { return incomeRequirement; }
    public void setIncomeRequirement(String incomeRequirement) { this.incomeRequirement = incomeRequirement; }
    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
