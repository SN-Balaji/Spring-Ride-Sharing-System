package com.project.rider_sharing_system.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
public class UserEntity {
    @Id
    @GeneratedValue
    Long userId;

    @NotBlank
    String userName;

    @NotBlank
    @Email
    String email;

    @NotBlank
    String password;

    @NotBlank
    String role;


}
