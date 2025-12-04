package com.project.rider_sharing_system.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class RideEntity {
    @Id
    @GeneratedValue
    Long id;

    Long userId;
    Long driverId;
    String origin;
    String destination;
    String status;
}
