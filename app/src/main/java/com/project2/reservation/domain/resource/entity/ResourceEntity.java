package com.project2.reservation.domain.resource.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.project2.reservation.domain.resource.enums.ResourceStatus;
import com.project2.reservation.domain.resource.enums.ResourceType;
import com.project2.reservation.domain.resource.dto.ResourceUpdateRequestDto;
import com.project2.reservation.global.entity.BaseTimeEntity;

@Entity
@Table(name = "resources")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResourceEntity extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "resource_id")
    private Long resourceId;

    @Column(name = "resource_type", nullable = false)
    private ResourceType resourceType; // MEETING_ROOM, EQUIPMENT

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "location", nullable = false)
    private String location;

    @Column(name = "status", nullable = false)
    private ResourceStatus status;

    @Column(name = "requires_approval", nullable = false)
    @Builder.Default
    private Boolean requiresApproval = false;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    public void update(ResourceUpdateRequestDto resourceUpdateRequestDto) {
        this.name = resourceUpdateRequestDto.getName();
        this.description = resourceUpdateRequestDto.getDescription();
        this.location = resourceUpdateRequestDto.getLocation();
        this.status = resourceUpdateRequestDto.getStatus();
        this.requiresApproval = resourceUpdateRequestDto.getRequiresApproval();
    }
}