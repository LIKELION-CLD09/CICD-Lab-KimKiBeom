package com.project2.reservation.domain.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.project2.reservation.domain.user.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByEmail(String email);

    boolean existsByEmail(String email);
    boolean existsByEmployeeNo(String employeeNo);
}
