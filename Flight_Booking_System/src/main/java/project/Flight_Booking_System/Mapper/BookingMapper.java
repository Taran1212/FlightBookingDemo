package project.Flight_Booking_System.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import project.Flight_Booking_System.DTO.BookingRequestDTO;
import project.Flight_Booking_System.model.Booking;

@Mapper(componentModel = "spring")

public interface BookingMapper {

    public Booking mapBookingRequestDTOtoBooking(BookingRequestDTO bookingRequestDTO);
}
