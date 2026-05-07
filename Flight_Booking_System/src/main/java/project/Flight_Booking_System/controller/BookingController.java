package project.Flight_Booking_System.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import project.Flight_Booking_System.DTO.BookingRequestDTO;
import project.Flight_Booking_System.service.BookingService;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/create")
    public void createBooking(@Valid @RequestBody BookingRequestDTO bookingRequestDTO){
        bookingService.Booking(bookingRequestDTO);
    }
}