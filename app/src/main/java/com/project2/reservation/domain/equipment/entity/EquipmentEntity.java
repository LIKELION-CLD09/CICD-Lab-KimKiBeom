package com.project2.reservation.domain.equipment.entity;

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
@Table(name = "equipments")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EquipmentEntity {
    @Id
    @Column(name = "resource_id")
    private Long resourceId;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "resource_id", nullable = false, unique = true)
    private ResourceEntity resource;

    @Column(name = "category", nullable = false)
    private String category;

    @Column(name = "model_name", nullable = false)
    private String modelName;

    @Column(name = "asset_code", nullable = false, unique = true)
    private String assetCode;
}