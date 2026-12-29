package com.project2.reservation.domain.meetingroom.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import jakarta.persistence.OneToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import com.project2.reservation.domain.resource.entity.ResourceEntity;
import jakarta.persistence.Id;
import jakarta.persistence.MapsId;

@Entity
@Table(name = "meeting_rooms")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MeetingRoomEntity {
    @Id
    @Column(name = "resource_id")
    private Long resourceId;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "resource_id", nullable = false, unique = true)
    private ResourceEntity resource;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;
}