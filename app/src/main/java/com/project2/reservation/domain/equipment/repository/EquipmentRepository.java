package com.project2.reservation.domain.equipment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project2.reservation.domain.equipment.entity.EquipmentEntity;
import java.util.Optional;

public interface EquipmentRepository extends JpaRepository<EquipmentEntity, Long> {
    boolean existsByAssetCode(String assetCode);
    Optional<EquipmentEntity> findByResource_ResourceId(Long resourceId);
}
