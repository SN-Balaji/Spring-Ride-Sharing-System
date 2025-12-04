package com.project.rider_sharing_system.Service;

import com.project.rider_sharing_system.DTO.LoginUserResponseDTO;
import com.project.rider_sharing_system.DTO.RegisterUserDTO;

import java.util.List;

public interface UserRegisterService {
    String RegisterUser(RegisterUserDTO register);
    List<LoginUserResponseDTO> getall();
}
