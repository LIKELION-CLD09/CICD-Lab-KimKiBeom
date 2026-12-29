package com.project2.reservation.domain.resource.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.project2.reservation.domain.resource.dto.ResourceCreateRequestDto;
import com.project2.reservation.domain.resource.service.ResourceService;
import com.project2.reservation.domain.resource.dto.ResourceResponseDto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.project2.reservation.domain.resource.dto.ResourceUpdateRequestDto;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.project2.reservation.global.security.CustomUserDetails;
import com.project2.reservation.domain.resource.dto.ResourceUpdateResponseDto;
import com.project2.reservation.domain.resource.dto.ResourceDeleteResponseDto;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.project2.reservation.domain.resource.enums.ResourceType;
import java.util.List;
import com.project2.reservation.domain.resource.dto.ResourceGetDetailResponseDto;
import com.project2.reservation.global.common.ApiResponse;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ResourceController {

    private final ResourceService resourceService;

    @PostMapping("/admin/resources")
    public ResponseEntity<ApiResponse<ResourceResponseDto>> createResource(@Valid @RequestBody ResourceCreateRequestDto resourceCreateRequestDto) {
        return ResponseEntity.ok(ApiResponse.ok(resourceService.createResource(resourceCreateRequestDto)));
    }

    @PutMapping("/admin/resources/{resourceId}")
    public ResponseEntity<ApiResponse<ResourceUpdateResponseDto>> updateResource(@PathVariable("resourceId") Long resourceId, 
                                                              @Valid @RequestBody ResourceUpdateRequestDto resourceUpdateRequestDto, 
                                                              @AuthenticationPrincipal CustomUserDetails admin) {
        return ResponseEntity.ok(ApiResponse.ok(resourceService.updateResource(resourceId, resourceUpdateRequestDto, admin)));
    }

    @DeleteMapping("/admin/resources/{resourceId}")
    public ResponseEntity<ApiResponse<ResourceDeleteResponseDto>> deleteResource(@PathVariable("resourceId") Long resourceId, 
                                                              @AuthenticationPrincipal CustomUserDetails admin) {
        return ResponseEntity.ok(ApiResponse.ok(resourceService.deleteResource(resourceId, admin)));
    }
    
    @GetMapping("/resources")
    public ResponseEntity<ApiResponse<List<ResourceResponseDto>>> getAvailableResource(@RequestParam(value = "resourceType", required = false) ResourceType resourceType) {
        return ResponseEntity.ok(ApiResponse.ok(resourceService.getAvailableResource(resourceType)));
    }
    
    @GetMapping("/resources/{resourceId}")
    public ResponseEntity<ApiResponse<ResourceGetDetailResponseDto>> getDetailResource(@PathVariable("resourceId") Long resourceId) {
        return ResponseEntity.ok(ApiResponse.ok(resourceService.getDetailResource(resourceId)));
    }
}
