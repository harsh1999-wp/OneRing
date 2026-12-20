package com.onering.management.controller;

import com.onering.management.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tenant")
public class TenantRouteController {

    public  final RouteService routeService;
    public TenantRouteController(RouteService routeService){
        this.routeService = routeService;

    }

    // curd

    //1.Create
    @PostMapping("/routes")
    public ResponseEntity<RouteService> create(@Valid @RequestBody RouteRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(routeService.create(request));
    }

    //2.Get all Tenant routes
    @GetMapping("/routes")
    public  ResponseEntity<List<RouteResponse>> findAll(){
        return ResponseEntity.ok(routeService.findAllForTenant());
    }

    //3.Get Tenant by Id
    @GetMapping("/routes/{id}")
    public ResponseEntity<RouteResponse> findById(@PathVariable Long id){
        return ResponseEntity.ok(routeService.findById());
    }

    // 4 .
    @PutMapping("/routes/{id}")
    public ResponseEntity<RouteResponse> update(@PathVariable Long id , @Valid @RequestBody RouteRequest request){
        return  ResponseEntity.ok(routeService.update(id , request));

    }

    //
    @PutMapping("/routes/{status}")
    public ResponseEntity<RouteResponse> changeStatus(@PathVariable Long id , @Valid @RequestBody RouteStatusRequest request){
        return ResponseEntity.ok(routeService.changeStatus(id , request));
    }

    @DeleteMapping()
    public ResponseEntity<Void> delete(@PathVariable Long id){
        routeService.delete(id);
        return ResponseEntity.noContent().build();
    }


}
