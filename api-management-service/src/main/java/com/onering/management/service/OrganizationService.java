package com.onering.management.service;

import com.onering.management.dto.request.OrganizationRequest;
import com.onering.management.dto.request.OrganizationStatusRequest;
import com.onering.management.dto.request.TenantAdminRequest;
import com.onering.management.dto.response.OrganizationResponse;
import com.onering.management.dto.response.TenantAdminResponse;
import com.onering.management.entity.Organization;
import com.onering.management.entity.OrganizationStatus;
import com.onering.management.exception.ApiException;
import com.onering.management.repository.ManagementUserRepository;
import com.onering.management.repository.OrganizationRepository;
import org.aspectj.weaver.reflect.IReflectionWorld;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final ManagementUserRepository managementUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final TenantContext tenantContext;

    public OrganizationService(OrganizationRepository organizationRepository, ManagementUserRepository managementUserRepository, PasswordEncoder passwordEncoder, TenantContext tenantContext) {
        this.organizationRepository = organizationRepository;
        this.managementUserRepository = managementUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.tenantContext = tenantContext;
    }

    @Transactional
    public OrganizationResponse create(OrganizationRequest request){

        long startedAt = System.nanoTime();

        Organization organization = new Organization();

        organization.setName(request.getName());
        organization.setSlug(request.getSlug());
        organization.setCreatedAt(LocalDateTime.now());
        organization.setUpdatedAt(LocalDateTime.now());
        organization.setStatus(OrganizationStatus.PENDING);

        organizationRepository.save(organization);

        return OrganizationResponse.from(organization);

    }

    @Transactional
    public List<OrganizationResponse> findAll(){

        List<OrganizationResponse> response = new ArrayList<OrganizationResponse>();

        for(Organization organization :
                organizationRepository.findAllByStatusNot(OrganizationStatus.DELETED)){
            response.add(OrganizationResponse.from(organization));
        }
        return response;
    }

    public OrganizationResponse findById(Long id){
        return OrganizationResponse.from(getOrganization(id));
    }

    @Transactional
    public OrganizationResponse update(Long id , OrganizationRequest request){
        long startedAt = System.nanoTime();

        Organization organization = new Organization();

        organization.setName(request.getName());
        organization.setSlug(request.getSlug());
        organization.setUpdatedAt(LocalDateTime.now());

        return  OrganizationResponse.from(organization);
    }

    @Transactional
    public OrganizationResponse changeStatus(Long id , OrganizationStatusRequest request){

        long startAt = System.nanoTime();
        Organization organization = getOrganization(id);

        if(request.getStatus() == OrganizationStatus.DELETED) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Use delete to soft-delete an organization");
        }
            organization.setStatus(request.getStatus());
            organization.setUpdatedAt(LocalDateTime.now());

            return OrganizationResponse.from(organization);

    }

    @Transactional
    public void delete(Long id) {
        long startedAt = System.nanoTime();

        Organization organization = getOrganization(id);
        organization.setStatus(OrganizationStatus.DELETED);
        organization.setDeletedAt(LocalDateTime.now());
        organization.setUpdatedAt(LocalDateTime.now());
    }

    public void checkUnique(String name , String slug , Long currentId ){
        if(organizationRepository.existsByNameIgnoreCase(name)){
            Organization current = currentId == null ?
                    null : organizationRepository.findById(currentId).orElse(null);

            if(current == null || !current.getName().equalsIgnoreCase(name)){
                throw new ApiException(HttpStatus.CONFLICT , "Organization name already exists");
            }
        }

        if(organizationRepository.existsByNameIgnoreCase(slug)){
            Organization current = currentId == null ?
                    null : organizationRepository.findById(currentId).orElse(null);

            if(current == null || !current.getSlug().equalsIgnoreCase(slug)){
                throw new ApiException(HttpStatus.CONFLICT, "Organization slug already exists");
            }
        }
    }

    private Organization getOrganization(Long id) {
        return organizationRepository.findByIdAndStatusNot(id, OrganizationStatus.DELETED)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Organization not found"));
    }

    //CURD for Tenant


    //curd for tenant organization
    @Transactional(readOnly = true)
    public OrganizationResponse getOwnOrganization(){
        return OrganizationResponse.from(tenantContext.getOrganization());
    }

    @Transactional
    public OrganizationResponse updateOrganization(TenantAdminRequest request){
        long startedAt = System.nanoTime();

        Organization organization = tenantContext.getOrganization();

        if(!organization.getName().equalsIgnoreCase(request.getUsername()) && organizationRepository.existsByNameIgnoreCase(request.getUsername())){
            throw new ApiException(HttpStatus.CONFLICT , "Organization name already present");
        }

        organization.setName(request.getUsername());
        organization.setUpdatedAt(LocalDateTime.now());

        return  OrganizationResponse.from(organization);
    }


}
