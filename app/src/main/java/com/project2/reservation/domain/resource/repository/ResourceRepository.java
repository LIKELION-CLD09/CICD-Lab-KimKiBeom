package com.project2.reservation.domain.resource.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project2.reservation.domain.resource.entity.ResourceEntity;
import com.project2.reservation.domain.resource.enums.ResourceType;
import com.project2.reservation.domain.resource.enums.ResourceStatus;
import java.util.List;

public interface ResourceRepository extends JpaRepository<ResourceEntity, Long> {
    List<ResourceEntity> findByResourceTypeAndStatus(ResourceType resourceType, ResourceStatus status);
    List<ResourceEntity> findByStatus(ResourceStatus status);
}
