package org.communitycompass.config;

import org.communitycompass.model.CommunityResource;
import org.communitycompass.model.HousingListing;
import org.communitycompass.model.ResidentIntake;
import org.communitycompass.repository.CommunityResourceRepository;
import org.communitycompass.repository.HousingListingRepository;
import org.communitycompass.repository.ResidentIntakeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seedData(ResidentIntakeRepository residents, CommunityResourceRepository resources, HousingListingRepository housing) {
        return args -> {
            if (residents.count() == 0) {
                ResidentIntake maria = new ResidentIntake();
                maria.setFirstName("Maria");
                maria.setLastName("Rivera");
                maria.setCity("Wilmington");
                maria.setAge(28);
                maria.setHousingStatus("Unstable housing");
                maria.setIncomeRange("Low income");
                maria.setEmploymentStatus("Seeking work");
                maria.setTransportationNeed(true);
                maria.setFoodNeed(true);
                maria.setWellnessNeed(true);
                maria.setEducationNeed(false);
                maria.setDocumentNeed(false);
                maria.setSafetyConcern(false);
                maria.setYouthTransition(false);
                residents.save(maria);
            }

            if (resources.count() == 0) {
                resources.save(resource("Wilmington Food Support Network", "Food access", "Emergency food pantry and weekly grocery support.", "302-555-0101", "https://example.org/food", "Wilmington, DE", "Verified"));
                resources.save(resource("Delaware Career Path Center", "Employment", "Resume, job search, and interview support.", "302-555-0102", "https://example.org/jobs", "New Castle County, DE", "Verified"));
                resources.save(resource("Community Transit Help", "Transportation", "Bus pass and ride coordination support.", "302-555-0103", "https://example.org/transit", "Wilmington, DE", "Needs Review"));
                resources.save(resource("Youth Independence Hub", "Youth services", "Support planning for young adults transitioning to independence.", "302-555-0104", "https://example.org/youth", "Delaware", "Verified"));
            }

            if (housing.count() == 0) {
                housing.save(house("Compass Apartments", "100 Market St", "Wilmington", "Low income / voucher friendly", "Income restricted", "302-555-0201", "https://example.org/compass", 39.7447, -75.5484));
                housing.save(house("Riverfront Homes", "50 River Rd", "Wilmington", "Market rate / income restricted units", "Varies", "302-555-0202", "https://example.org/riverfront", 39.7357, -75.5610));
                housing.save(house("Hope Landing", "25 Hope Ave", "Newark", "Youth transition housing", "Program referral", "302-555-0203", "https://example.org/hope", 39.6837, -75.7497));
            }
        };
    }

    private CommunityResource resource(String name, String category, String description, String phone, String website, String address, String status) {
        CommunityResource resource = new CommunityResource();
        resource.setName(name);
        resource.setCategory(category);
        resource.setDescription(description);
        resource.setPhone(phone);
        resource.setWebsite(website);
        resource.setAddress(address);
        resource.setVerifiedStatus(status);
        return resource;
    }

    private HousingListing house(String name, String address, String city, String eligibility, String income, String phone, String website, Double lat, Double lng) {
        HousingListing listing = new HousingListing();
        listing.setName(name);
        listing.setAddress(address);
        listing.setCity(city);
        listing.setEligibilityType(eligibility);
        listing.setIncomeRequirement(income);
        listing.setContactPhone(phone);
        listing.setWebsite(website);
        listing.setLatitude(lat);
        listing.setLongitude(lng);
        return listing;
    }
}
