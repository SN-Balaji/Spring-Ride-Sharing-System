package com.project.rider_sharing_system.Repository;

import com.project.rider_sharing_system.Entity.RideEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RideRepository extends JpaRepository<RideEntity,Long> {
    List<RideEntity> findByStatus(String status);
    List<RideEntity> findByUserId(Long userId);
}
