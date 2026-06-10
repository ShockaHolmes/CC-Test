package org.communitycompass.controller;

import jakarta.validation.Valid;
import org.communitycompass.dto.IntakeCreateRequest;
import org.communitycompass.dto.ResidentPublicDTO;
import org.communitycompass.mapper.DtoMapper;
import org.communitycompass.model.ResidentIntake;
import org.communitycompass.repository.ResidentIntakeRepository;
import org.communitycompass.service.RiskService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/intake")
public class IntakeController {
    private final ResidentIntakeRepository repository;
    private final RiskService riskService;

    public IntakeController(ResidentIntakeRepository repository, RiskService riskService) {
        this.repository = repository;
        this.riskService = riskService;
    }

    @PostMapping
    public ResidentPublicDTO create(@Valid @RequestBody IntakeCreateRequest request) {
        ResidentIntake intake = new ResidentIntake();
        intake.setFirstName(request.firstName);
        intake.setLastName(request.lastName);
        intake.setCity(request.city);
        intake.setAge(request.age);
        intake.setHousingStatus(request.housingStatus);
        intake.setIncomeRange(request.incomeRange);
        intake.setEmploymentStatus(request.employmentStatus);
        intake.setTransportationNeed(Boolean.TRUE.equals(request.transportationNeed));
        intake.setFoodNeed(Boolean.TRUE.equals(request.foodNeed));
        intake.setEducationNeed(Boolean.TRUE.equals(request.educationNeed));
        intake.setWellnessNeed(Boolean.TRUE.equals(request.wellnessNeed));
        intake.setDocumentNeed(Boolean.TRUE.equals(request.documentNeed));
        intake.setSafetyConcern(Boolean.TRUE.equals(request.safetyConcern));
        intake.setYouthTransition(Boolean.TRUE.equals(request.youthTransition));
        ResidentIntake saved = repository.save(intake);
        return DtoMapper.toPublicResident(saved, riskService);
    }

    @GetMapping("/{id}")
    public ResidentPublicDTO get(@PathVariable Long id) {
        ResidentIntake intake = repository.findById(id).orElseThrow();
        return DtoMapper.toPublicResident(intake, riskService);
    }
}
