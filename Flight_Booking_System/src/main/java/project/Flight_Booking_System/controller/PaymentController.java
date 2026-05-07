package project.Flight_Booking_System.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import project.Flight_Booking_System.DTO.PaymentRequestDTO;
import project.Flight_Booking_System.DTO.TicketResponseDTO;
import project.Flight_Booking_System.service.PaymentService;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/make")
    public TicketResponseDTO makePayment(@Valid @RequestBody PaymentRequestDTO paymentRequestDTO) {
        return paymentService.makePayment(paymentRequestDTO);
    }
}