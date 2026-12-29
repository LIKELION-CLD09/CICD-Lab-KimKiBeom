package com.project2.reservation.domain.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project2.reservation.domain.reservation.entity.ReservationEntity;
import java.util.List;
import java.time.LocalDateTime;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.project2.reservation.domain.reservation.enums.ReservationStatus;

public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {
    List<ReservationEntity> findByResource_ResourceId(Long resourceId);
    List<ReservationEntity> findByUser_UserId(Long userId);
    List<ReservationEntity> findAllByStatus(ReservationStatus status);
    @Query("""
        SELECT COUNT(r) > 0
        FROM ReservationEntity r
        WHERE r.resource.resourceId = :resourceId
        AND (r.status IN (:statuses))
        AND r.startAt < :endAt
        AND r.endAt > :startAt
        """)
    boolean existsOverlappingReservation(
            @Param("resourceId") Long resourceId, 
            @Param("statuses") List<ReservationStatus> statuses,
            @Param("startAt") LocalDateTime startAt, 
            @Param("endAt") LocalDateTime endAt
    );
}
