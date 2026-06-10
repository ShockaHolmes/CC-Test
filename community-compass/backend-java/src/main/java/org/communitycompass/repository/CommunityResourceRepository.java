package org.communitycompass.repository;

import org.communitycompass.model.CommunityResource;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommunityResourceRepository extends JpaRepository<CommunityResource, Long> {
    List<CommunityResource> findByActiveTrue();
    List<CommunityResource> findByActiveTrueAndCategoryIgnoreCase(String category);
}
