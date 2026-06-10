package org.communitycompass.service;

import org.communitycompass.dto.HousingMatchDTO;
import org.communitycompass.model.HousingListing;
import org.communitycompass.model.ResidentIntake;
import org.communitycompass.repository.HousingListingRepository;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;

@Service
public class HousingMatchService {
    private final HousingListingRepository housingListingRepository;

    public HousingMatchService(HousingListingRepository housingListingRepository) {
        this.housingListingRepository = housingListingRepository;
    }

    public List<HousingMatchDTO> matchesFor(ResidentIntake intake) {
        return housingListingRepository.findByActiveTrue().stream()
                .sorted(Comparator.comparing((HousingListing h) -> score(h, intake)).reversed())
                .map(h -> new HousingMatchDTO(
                        h.getId(),
                        h.getName(),
                        h.getAddress(),
                        h.getCity(),
                        h.getEligibilityType(),
                        h.getContactPhone(),
                        h.getWebsite(),
                        h.getLatitude(),
                        h.getLongitude(),
                        reason(h, intake)
                ))
                .toList();
    }

    private int score(HousingListing listing, ResidentIntake intake) {
        int score = 0;
        if (same(listing.getCity(), intake.getCity())) score += 30;
        if (contains(listing.getEligibilityType(), "low") && contains(intake.getIncomeRange(), "low")) score += 30;
        if (contains(listing.getEligibilityType(), "voucher")) score += 10;
        if (contains(intake.getHousingStatus(), "unstable")) score += 20;
        return score;
    }

    private String reason(HousingListing listing, ResidentIntake intake) {
        if (same(listing.getCity(), intake.getCity())) {
            return "This option is in your city and matches your housing profile.";
        }
        return "This option may fit your housing profile. Confirm eligibility and availability with the provider.";
    }

    private boolean contains(String value, String target) {
        return value != null && value.toLowerCase().contains(target);
    }

    private boolean same(String a, String b) {
        return a != null && b != null && a.equalsIgnoreCase(b);
    }
}
