package com.project.rider_sharing_system.DTO;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonPropertyOrder({"userId","name","role"})
public class LoginUserResponseDTO {
    private Long userId;
    private String name;
    private String role;

}
