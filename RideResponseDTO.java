package com.project.rider_sharing_system.DTO;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonPropertyOrder({"rideId","userId","driverId","status","origin","destination"})
public class RideResponseDTO {
    private Long rideId;
    private Long userId;
    private Long driverId;
    private String status;
    private String origin;
    private String destination;


}
