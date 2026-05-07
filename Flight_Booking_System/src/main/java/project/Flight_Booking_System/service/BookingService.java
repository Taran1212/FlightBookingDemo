package project.Flight_Booking_System.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import project.Flight_Booking_System.DTO.BookingRequestDTO;
import project.Flight_Booking_System.Mapper.BookingMapper;
import project.Flight_Booking_System.model.Booking;
import project.Flight_Booking_System.model.Flight;
import project.Flight_Booking_System.model.Passenger;
import project.Flight_Booking_System.model.UserModel;
import project.Flight_Booking_System.repository.BookingRepository;
import project.Flight_Booking_System.repository.FlightRepository;
import project.Flight_Booking_System.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.util.stream.StreamSupport.stream;

@Service
public class BookingService {

    @Autowired
    private BookingMapper bookingMapper;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookingRepository bookingRepository;


    public void Booking(BookingRequestDTO bookingRequestDTO){

        Flight f1 = flightRepository.findById(bookingRequestDTO.getFlight_id())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Flight not found"
                ));

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        UserModel user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "not logged in"
                ));

        int passengerCount = bookingRequestDTO.getPassengerList().size();

        if (f1.getAvailableSeats() < passengerCount) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Not enough seats available"
            );
        }

        Booking b1 = bookingMapper.mapBookingRequestDTOtoBooking(bookingRequestDTO);

        b1.setUserModel(user);
        b1.setFlight(f1);
        b1.setStatus("CONFIRMED");

        f1.setAvailableSeats(f1.getAvailableSeats() - passengerCount);

        List<Passenger> p1 = bookingRequestDTO.getPassengerList().stream().map(x -> {

            Passenger passenger = new Passenger();
            passenger.setName(x.getName());
            passenger.setAge(x.getAge());
            passenger.setSeatNumber(x.getSeatNumber());
            passenger.setBooking(b1);

            return passenger;
        }).collect(Collectors.toList());

        b1.setPassenger(p1);

        bookingRepository.save(b1);
        flightRepository.save(f1);
    }
}
