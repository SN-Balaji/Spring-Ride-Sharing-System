package com.project.rider_sharing_system.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginUserRequestDTO {
    @NotBlank
    @Email
    String email;

    @NotBlank
    String password;
}
