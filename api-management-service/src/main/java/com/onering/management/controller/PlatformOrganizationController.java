package com.onering.management.controller;

import com.onering.management.dto.request.OrganizationRequest;
import com.onering.management.dto.request.OrganizationStatusRequest;
import com.onering.management.dto.response.OrganizationResponse;
import com.onering.management.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class PlatformOrganizationController {

    private final OrganizationService organizationService;

    public PlatformOrganizationController(OrganizationService organizationService){
        this.organizationService = organizationService;

    }

    @PostMapping()
    public ResponseEntity<OrganizationResponse> create(@Valid @RequestBody OrganizationRequest request){
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(organizationService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<OrganizationResponse>> findAll(){
        return ResponseEntity.ok(organizationService.findAll());
    }

    //To update the order status

    @PutMapping()
    public ResponseEntity<OrganizationResponse> update(@PathVariable Long id,
                                                       @Valid @RequestBody
                                                       OrganizationRequest request){
        return ResponseEntity.ok(organizationService.update(id , request));
    }

    //


    @PatchMapping()
    public ResponseEntity<OrganizationResponse> changeStatus(@PathVariable Long id,
                                                       @Valid @RequestBody
                                                       OrganizationStatusRequest request){
        return ResponseEntity.ok(organizationService.changeStatus(id , request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> Delete(@PathVariable Long id){
        organizationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
