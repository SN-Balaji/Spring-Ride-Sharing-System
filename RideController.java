package com.project.rider_sharing_system.Controller;

import com.project.rider_sharing_system.DTO.RideRequestDTO;
import com.project.rider_sharing_system.DTO.RideResponseDTO;
import com.project.rider_sharing_system.Service.RideService;
import com.project.rider_sharing_system.Service.RideServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ride")
public class RideController {
    private final RideService rideService;

    @PostMapping
    ResponseEntity<RideResponseDTO> request(@RequestBody RideRequestDTO reqRide){
        return new ResponseEntity<>(rideService.requestRide(reqRide), HttpStatus.OK);
    }

    @GetMapping("/listRides")
    ResponseEntity<Page<RideResponseDTO>> listRide(@RequestParam int page, @RequestParam int size){
        return new ResponseEntity<>(rideService.listRides(page,size),HttpStatus.OK);
    }

    @GetMapping("/rideDetails")
    ResponseEntity<List<RideResponseDTO>> listRideDetails(@RequestParam Long Id){
        return new ResponseEntity<>(rideService.rideDetails(Id),HttpStatus.OK);
    }

    @GetMapping("/findByUserId")
    ResponseEntity<List<RideResponseDTO>> findByUserId(@RequestParam Long userId){
        return new ResponseEntity<>(rideService.rideForAUser(userId),HttpStatus.OK);
    }
}
