package com.onering.management.repository;

import com.onering.management.dto.request.OrganizationRequest;
import com.onering.management.dto.response.OrganizationResponse;
import com.onering.management.entity.Organization;
import com.onering.management.entity.OrganizationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, Long> {

    boolean existsByNameIgnoreCase(String name);
    boolean existsBySlugIgnoreCase(String slug);
    List<Organization> findAllByStatusNot(OrganizationStatus status);
    Optional<Organization> findByIdAndStatusNot(Long id, OrganizationStatus status);

}
