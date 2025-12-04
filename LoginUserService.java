package com.project.rider_sharing_system.Service;

import com.project.rider_sharing_system.DTO.LoginUserRequestDTO;
import com.project.rider_sharing_system.DTO.LoginUserResponseDTO;

public interface LoginUserService {
    LoginUserResponseDTO loginResponse(LoginUserRequestDTO login);
}
