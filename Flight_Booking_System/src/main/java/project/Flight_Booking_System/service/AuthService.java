package project.Flight_Booking_System.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import project.Flight_Booking_System.DTO.UserModelLoginRequestDTO;
import project.Flight_Booking_System.DTO.UserModelRegisterRequestDTO;
import project.Flight_Booking_System.DTO.UserModelResponseDTO;
import project.Flight_Booking_System.Mapper.UserMapper;
import project.Flight_Booking_System.model.UserModel;
import project.Flight_Booking_System.repository.UserRepository;
@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private EmailService emailService;

    // ================= REGISTER =================
    public String register(UserModelRegisterRequestDTO dto) {

        UserModel user = userMapper.mapUserRequestDTOToUserModel(dto);

        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setEmailVerified(false);

        String otp = generateOtp();
        user.setOtp(otp);

        userRepository.save(user);

        emailService.sendEmail(
                user.getEmail(),
                "OTP Verification",
                "Your OTP is: " + otp
        );

        return "OTP sent to email. Please verify before login.";
    }

    // ================= VERIFY OTP =================
    public String verifyOtp(String email, String otp) {

        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"USER NOT FOUND"));;

        if (user == null) {
            return "User not found";
        }

        if (user.isEmailVerified()) {
            return "Already verified";
        }

        if (user.getOtp() != null && user.getOtp().equals(otp)) {
            user.setEmailVerified(true);
            user.setOtp(null);
            userRepository.save(user);
            return "Email verified successfully";
        }

        return "Invalid OTP";
    }

    // ================= LOGIN =================
    public String login(UserModelLoginRequestDTO dto) {

        UserModel user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"USER NOT FOUND"));

        if (user == null) {
            return "User not found";
        }

        if (!user.isEmailVerified()) {
            return "Email not verified. Please verify OTP first.";
        }

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getEmail(),
                        dto.getPassword()
                )
        );

        return jwtService.generateToken(dto.getEmail());
    }

    // ================= OTP GENERATOR =================
    private String generateOtp() {
        return String.valueOf((int)(Math.random() * 900000) + 100000);
    }
}