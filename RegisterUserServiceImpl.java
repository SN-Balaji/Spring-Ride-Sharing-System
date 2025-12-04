package com.project.rider_sharing_system.Service;

import com.project.rider_sharing_system.DTO.LoginUserResponseDTO;
import com.project.rider_sharing_system.DTO.RegisterUserDTO;
import com.project.rider_sharing_system.Entity.UserEntity;
import com.project.rider_sharing_system.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RegisterUserServiceImpl implements UserRegisterService{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public String RegisterUser(RegisterUserDTO register) {
        Optional<UserEntity> exist=userRepository.findByEmail(register.getEmail());
        if(exist.isPresent()){
            return "User already exists";
        }
        UserEntity user=new UserEntity();
        user.setUserName(register.getName());
        user.setEmail(register.getEmail());
        user.setPassword(passwordEncoder.encode(register.getPassword()));
        user.setRole(register.getRole());

        UserEntity saved=userRepository.save(user);

        return "Registration Successful";
    }

    @Override
    public List<LoginUserResponseDTO> getall() {
        return userRepository.findAll()
                .stream()
                .map(user->new LoginUserResponseDTO(
                        user.getUserId(),
                        user.getUserName(),
                        user.getRole()
                ))
                .toList();
    }


}
