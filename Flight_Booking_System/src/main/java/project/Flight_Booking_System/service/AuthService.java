package project.Flight_Booking_System.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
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
    private PasswordEncoder b1;

    @Autowired
    private AuthenticationManager am;

    @Autowired
    private JwtService jwt;

    @Autowired
    private UserMapper userMapper;

    public UserModelResponseDTO register(UserModelRegisterRequestDTO userModelRequestDTO){

        UserModel user = userMapper.mapUserRequestDTOToUserModel(userModelRequestDTO);
        user.setPassword(b1.encode(user.getPassword()));
        UserModel user1 = userRepository.save(user);


        return userMapper.mapUserModelToUserModelResponseDTO(user1);
    }

    public String login(UserModelLoginRequestDTO userModelLoginRequestDTO){

        Authentication authenticate = am.
                authenticate(new UsernamePasswordAuthenticationToken(userModelLoginRequestDTO.getEmail(),userModelLoginRequestDTO.getPassword()));


        if(authenticate.isAuthenticated()){
            return jwt.generateToken(userModelLoginRequestDTO.getEmail());
        }

        return "not authenticated";

    }
}
