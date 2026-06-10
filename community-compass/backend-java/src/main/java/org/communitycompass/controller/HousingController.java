package org.communitycompass.controller;

import org.communitycompass.dto.HousingMatchDTO;
import org.communitycompass.model.HousingListing;
import org.communitycompass.model.ResidentIntake;
import org.communitycompass.repository.HousingListingRepository;
import org.communitycompass.repository.ResidentIntakeRepository;
import org.communitycompass.service.HousingMatchService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/housing")
public class HousingController {
    private final HousingListingRepository housingRepository;
    private final ResidentIntakeRepository intakeRepository;
    private final HousingMatchService housingMatchService;

    public HousingController(HousingListingRepository housingRepository, ResidentIntakeRepository intakeRepository, HousingMatchService housingMatchService) {
        this.housingRepository = housingRepository;
        this.intakeRepository = intakeRepository;
        this.housingMatchService = housingMatchService;
    }

    @GetMapping
    public List<HousingListing> list() {
        return housingRepository.findByActiveTrue();
    }

    @GetMapping("/matches/{residentId}")
    public List<HousingMatchDTO> matches(@PathVariable Long residentId) {
        ResidentIntake intake = intakeRepository.findById(residentId).orElseThrow();
        return housingMatchService.matchesFor(intake);
    }
}
