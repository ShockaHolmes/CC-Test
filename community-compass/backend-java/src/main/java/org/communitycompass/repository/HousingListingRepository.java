package org.communitycompass.repository;

import org.communitycompass.model.HousingListing;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HousingListingRepository extends JpaRepository<HousingListing, Long> {
    List<HousingListing> findByActiveTrue();
}
