package project.Flight_Booking_System.Mapper;

import org.mapstruct.Mapper;
import project.Flight_Booking_System.DTO.FlightRequestDTO;
import project.Flight_Booking_System.DTO.FlightResponseDTO;
import project.Flight_Booking_System.model.Flight;

@Mapper(componentModel = "spring")
public interface FlightMapper {

    public Flight mapFlightRequestDTOToFlight(FlightRequestDTO flightRequestDTO);

    public FlightResponseDTO mapFlightToFlightResponseDTO(Flight flight);
}
