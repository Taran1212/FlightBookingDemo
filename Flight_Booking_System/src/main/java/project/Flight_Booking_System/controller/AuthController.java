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
    public String register(@RequestBody UserModelRegisterRequestDTO dto) {
        return authService.register(dto);
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String email,
                            @RequestParam String otp) {
        return authService.verifyOtp(email, otp);
    }

    @PostMapping("/login")
    public String login(@RequestBody UserModelLoginRequestDTO dto) {
        return authService.login(dto);
    }
}