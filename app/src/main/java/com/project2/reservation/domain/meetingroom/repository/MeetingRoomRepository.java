package com.project2.reservation.domain.meetingroom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project2.reservation.domain.meetingroom.entity.MeetingRoomEntity;
import java.util.Optional;

public interface MeetingRoomRepository extends JpaRepository<MeetingRoomEntity, Long> {
    Optional<MeetingRoomEntity> findByResource_ResourceId(Long resourceId);
}
