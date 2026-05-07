package project.Flight_Booking_System.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import project.Flight_Booking_System.DTO.UserModelLoginRequestDTO;
import project.Flight_Booking_System.DTO.UserModelRegisterRequestDTO;
import project.Flight_Booking_System.DTO.UserModelResponseDTO;
import project.Flight_Booking_System.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public UserModelResponseDTO register(
            @Valid @RequestBody UserModelRegisterRequestDTO userModelRequestDTO){

        return authService.register(userModelRequestDTO);
    }

    @PostMapping("/login")
    public String login(
            @Valid @RequestBody UserModelLoginRequestDTO user){

        return authService.login(user);
    }
}