package com.project.rider_sharing_system.Service;

import com.project.rider_sharing_system.DTO.RideRequestDTO;
import com.project.rider_sharing_system.DTO.RideResponseDTO;
import com.project.rider_sharing_system.Entity.RideEntity;
import com.project.rider_sharing_system.Repository.RideRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RideServiceImpl implements RideService {
    private final RideRepository rideRepository;

    @Transactional
    @Override
    public RideResponseDTO requestRide(RideRequestDTO request){
            RideEntity ride = new RideEntity();
            ride.setUserId(request.getUserId());
            ride.setOrigin(request.getOrigin());
            ride.setDestination(request.getDestination());
            ride.setStatus("PENDING");

            RideEntity saved = rideRepository.save(ride);

            RideResponseDTO resp = new RideResponseDTO();
            resp.setRideId(saved.getId());
            resp.setUserId(saved.getUserId());
            resp.setDriverId(saved.getDriverId());
            resp.setOrigin(saved.getOrigin());
            resp.setDestination(saved.getDestination());
            resp.setStatus(ride.getStatus());


        return resp;
    }

    @Override
    public Page<RideResponseDTO> listRides(int page, int size) {
        Pageable pageable= PageRequest.of(page,size);
        return rideRepository.findAll(pageable)
                .map(rideEntity -> {
                    RideResponseDTO resp=new RideResponseDTO();
                    resp.setRideId(rideEntity.getId());
                    resp.setDriverId(rideEntity.getDriverId());
                    resp.setUserId(rideEntity.getUserId());
                    resp.setStatus(rideEntity.getStatus());
                    resp.setOrigin(rideEntity.getOrigin());
                    resp.setDestination(rideEntity.getDestination());
                    return resp;
                });
    }

    @Override
    public List<RideResponseDTO> rideDetails(Long Id){
        return rideRepository.findById(Id)
                .stream()
                .map(rideEntity -> new RideResponseDTO(
                        rideEntity.getId(),
                        rideEntity.getUserId(),
                        rideEntity.getDriverId(),
                        rideEntity.getStatus(),
                        rideEntity.getOrigin(),
                        rideEntity.getDestination()
                ))
                .toList();
    }

    @Override
    public List<RideResponseDTO> rideForAUser(Long userId) {
        return rideRepository.findByUserId(userId)
                .stream()
                .map(rideEntity -> new RideResponseDTO(
                        rideEntity.getId(),
                        rideEntity.getUserId(),
                        rideEntity.getDriverId(),
                        rideEntity.getStatus(),
                        rideEntity.getOrigin(),
                        rideEntity.getDestination()
                ))
                .toList();
    }
}
