package com.project.rider_sharing_system.Service;

import com.project.rider_sharing_system.DTO.LoginUserRequestDTO;
import com.project.rider_sharing_system.DTO.LoginUserResponseDTO;
import com.project.rider_sharing_system.Entity.UserEntity;
import com.project.rider_sharing_system.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoginUserServiceImpl implements LoginUserService{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public LoginUserResponseDTO loginResponse(LoginUserRequestDTO login) {
        UserEntity user=userRepository.findByEmail(login.getEmail())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not Found"));

        boolean ok=passwordEncoder.matches(login.getPassword(), user.getPassword());
        if(!ok){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Invalid Username or Password");
        }

        LoginUserResponseDTO resp=new LoginUserResponseDTO();
        resp.setUserId(user.getUserId());
        resp.setName(user.getUserName());
        resp.setRole(user.getRole());
        return resp;
    }

}



