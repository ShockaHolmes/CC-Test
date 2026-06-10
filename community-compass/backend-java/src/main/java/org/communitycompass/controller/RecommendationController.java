package org.communitycompass.controller;

import org.communitycompass.dto.RecommendationDTO;
import org.communitycompass.model.ResidentIntake;
import org.communitycompass.repository.ResidentIntakeRepository;
import org.communitycompass.service.RecommendationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    private final ResidentIntakeRepository intakeRepository;
    private final RecommendationService recommendationService;

    public RecommendationController(ResidentIntakeRepository intakeRepository, RecommendationService recommendationService) {
        this.intakeRepository = intakeRepository;
        this.recommendationService = recommendationService;
    }

    @GetMapping("/{residentId}")
    public List<RecommendationDTO> getRecommendations(@PathVariable Long residentId) {
        ResidentIntake intake = intakeRepository.findById(residentId).orElseThrow();
        return recommendationService.recommend(intake);
    }
}
