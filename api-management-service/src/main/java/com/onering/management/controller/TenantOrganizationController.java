package com.onering.management.controller;

import com.onering.management.dto.response.OrganizationResponse;
import com.onering.management.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tenant/organization")
public class TenantOrganizationController {

    private  final OrganizationService organizationService;

    public  TenantOrganizationController(OrganizationService organizationService){
        this.organizationService = organizationService;
    }

    //1. get
    @GetMapping
    public ResponseEntity<OrganizationResponse> getOwnOrganization(){
        return ResponseEntity.ok(organizationService.getOwnOrganization());
    }



    //2. update
    public ResponseEntity<OrganizationResponse> updateOrganization(@Valid @RequestBody TenantOrganizationRequest request){
        return  ResponseEntity.ok(organizationService.updateOrganization(request));
    }
}
