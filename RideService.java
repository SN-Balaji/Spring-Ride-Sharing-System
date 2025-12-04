package com.project.rider_sharing_system.Service;

import com.project.rider_sharing_system.DTO.RideRequestDTO;
import com.project.rider_sharing_system.DTO.RideResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface RideService {
    RideResponseDTO requestRide(RideRequestDTO request);
    Page<RideResponseDTO> listRides(int page, int size);
    List<RideResponseDTO> rideDetails(Long Id);
    List<RideResponseDTO> rideForAUser(Long userId);
}
