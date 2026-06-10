package org.communitycompass.controller;

import org.communitycompass.dto.DashboardDTO;
import org.communitycompass.mapper.DtoMapper;
import org.communitycompass.model.ResidentIntake;
import org.communitycompass.repository.ResidentIntakeRepository;
import org.communitycompass.service.RecommendationService;
import org.communitycompass.service.RiskService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final ResidentIntakeRepository intakeRepository;
    private final RiskService riskService;
    private final RecommendationService recommendationService;

    public DashboardController(ResidentIntakeRepository intakeRepository, RiskService riskService, RecommendationService recommendationService) {
        this.intakeRepository = intakeRepository;
        this.riskService = riskService;
        this.recommendationService = recommendationService;
    }

    @GetMapping("/{residentId}")
    public DashboardDTO getDashboard(@PathVariable Long residentId) {
        ResidentIntake intake = intakeRepository.findById(residentId).orElseThrow();
        return DtoMapper.toDashboard(intake, riskService, recommendationService.recommend(intake));
    }
}
