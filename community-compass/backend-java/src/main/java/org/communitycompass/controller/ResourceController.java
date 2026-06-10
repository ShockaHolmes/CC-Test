package org.communitycompass.controller;

import jakarta.validation.Valid;
import org.communitycompass.dto.ResourceCreateRequest;
import org.communitycompass.dto.ResourceDTO;
import org.communitycompass.mapper.DtoMapper;
import org.communitycompass.model.CommunityResource;
import org.communitycompass.repository.CommunityResourceRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/resources")
public class ResourceController {
    private final CommunityResourceRepository repository;

    public ResourceController(CommunityResourceRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ResourceDTO> list(@RequestParam(required = false) String category) {
        List<CommunityResource> resources = category == null || category.isBlank()
                ? repository.findByActiveTrue()
                : repository.findByActiveTrueAndCategoryIgnoreCase(category);
        return resources.stream().map(DtoMapper::toResourceDTO).toList();
    }

    @PostMapping
    public ResourceDTO create(@Valid @RequestBody ResourceCreateRequest request) {
        CommunityResource resource = new CommunityResource();
        resource.setName(request.name);
        resource.setCategory(request.category);
        resource.setDescription(request.description);
        resource.setPhone(request.phone);
        resource.setWebsite(request.website);
        resource.setEmail(request.email);
        resource.setAddress(request.address);
        resource.setVerifiedStatus(request.verifiedStatus == null ? "Needs Review" : request.verifiedStatus);
        return DtoMapper.toResourceDTO(repository.save(resource));
    }
}
