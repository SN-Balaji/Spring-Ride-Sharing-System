package com.project.rider_sharing_system.Controller;

import com.project.rider_sharing_system.DTO.LoginUserRequestDTO;
import com.project.rider_sharing_system.DTO.LoginUserResponseDTO;
import com.project.rider_sharing_system.DTO.RegisterUserDTO;
import com.project.rider_sharing_system.Service.LoginUserService;
import com.project.rider_sharing_system.Service.UserRegisterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user")
public class UserController {
    private final UserRegisterService userRegisterService;
    private final LoginUserService loginUserService;

    @PostMapping("/register")
    ResponseEntity<String> registerUser(@RequestBody RegisterUserDTO register){
        return new ResponseEntity<>(userRegisterService.RegisterUser(register), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    ResponseEntity<LoginUserResponseDTO> loginUser(@RequestBody LoginUserRequestDTO login){
        return new ResponseEntity<>(loginUserService.loginResponse(login),HttpStatus.OK);
    }
    @GetMapping("/getAll")
    ResponseEntity<List<LoginUserResponseDTO>> getAll(){
        return new ResponseEntity<>(userRegisterService.getall(),HttpStatus.OK);
    }

}
