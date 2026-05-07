package project.Flight_Booking_System.Mapper;

import org.mapstruct.Mapper;
import project.Flight_Booking_System.DTO.UserModelRegisterRequestDTO;
import project.Flight_Booking_System.DTO.UserModelResponseDTO;
import project.Flight_Booking_System.model.UserModel;

@Mapper(componentModel = "spring")
public interface UserMapper {

    public UserModelResponseDTO mapUserModelToUserModelResponseDTO(UserModel usermodel);

    public UserModel mapUserRequestDTOToUserModel(UserModelRegisterRequestDTO userModelRequestDTO);
}
