package com.Edgeway.api_management_service.controller;
import com.Edgeway.api_management_service.dto.requestDto.OrganizationRequest;
import com.Edgeway.api_management_service.dto.requestDto.OrganizationstatusRequest;
import com.Edgeway.api_management_service.dto.requestDto.TenantAdminRequest;
import com.Edgeway.api_management_service.dto.responseDto.OrganizationResponse;
import com.Edgeway.api_management_service.dto.responseDto.TenantAdminResponse;
import com.Edgeway.api_management_service.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/platform/organizations")
public class PlatformOrganizationController {

    public OrganizationService organizationService;

    public PlatformOrganizationController(OrganizationService organizationService)
    {
        this.organizationService = organizationService;
    }

    // Oraganization Crud Api

    @PostMapping
    public ResponseEntity<OrganizationResponse> create
            (@Valid @RequestBody OrganizationRequest request)
    {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(organizationService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<OrganizationResponse>> findAll()
    {
        return ResponseEntity.ok(organizationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrganizationResponse> findById(@PathVariable Long id)
    {
        return ResponseEntity.ok(organizationService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrganizationResponse> update(@PathVariable Long id,
                                                       @Valid @RequestBody OrganizationRequest request)
    {
        return ResponseEntity.ok(organizationService.update(id,request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<OrganizationResponse> changeStatus(@PathVariable Long id,
                                                             @Valid @RequestBody OrganizationstatusRequest request)
    {
        return ResponseEntity.ok(organizationService.changeStatus(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id)
    {
        organizationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Tenant Admin CRUD API

    @PostMapping("/{organizationId}/tenant-admin")
    public ResponseEntity<TenantAdminResponse> createTanantAdmin(
            @PathVariable Long organizationId, @Valid @RequestBody TenantAdminRequest request)
    {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(organizationService.createTenantAdmin(organizationId, request));
    }

    @GetMapping("/{organizationId}/tenant-admin")
    public ResponseEntity<TenantAdminResponse> getTenantAdmin(@PathVariable Long organizationId)
    {
        return ResponseEntity.ok(organizationService.getTenantAdmin(organizationId));
    }

    @PutMapping("/{organizationId}/tenant-admin")
    public ResponseEntity<TenantAdminResponse> updateTenantAdmin(@PathVariable Long organizationId,
                                                                 TenantAdminRequest request)
    {
        return ResponseEntity.ok(organizationService.updateTenantAdmin(organizationId, request));
    }

    @DeleteMapping("/{organizationId}/tenant-admin")
    public ResponseEntity<Void> deleteTenantAdmin(Long organizationId)
    {
        organizationService.deleteTenantAdmin(organizationId);
        return ResponseEntity.noContent().build();
    }
}
