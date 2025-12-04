package com.project.rider_sharing_system.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RideRequestDTO {
    @NotNull
    private Long userId;

    @NotBlank
    private String origin;

    @NotBlank
    private String destination;

}
