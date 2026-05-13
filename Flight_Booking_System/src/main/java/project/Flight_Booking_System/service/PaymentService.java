package project.Flight_Booking_System.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import project.Flight_Booking_System.DTO.PaymentRequestDTO;
import project.Flight_Booking_System.DTO.TicketResponseDTO;
import project.Flight_Booking_System.model.Booking;
import project.Flight_Booking_System.model.Payment;
import project.Flight_Booking_System.repository.BookingRepository;
import project.Flight_Booking_System.repository.PaymentRepository;

import java.time.LocalDate;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TicketService ticketService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private NotificationService notificationService;

    public TicketResponseDTO makePayment(PaymentRequestDTO dto) {

        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found")
                );

        if (!"PENDING".equalsIgnoreCase(booking.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Payment allowed only for PENDING bookings"
            );
        }

        Payment existingPayment = paymentRepository.findByBookingId(dto.getBookingId());
        if (existingPayment != null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Payment already done"
            );
        }
        int passengerCount = booking.getPassenger().size();
        int pricePerSeat = booking.getFlight().getPricePerSeat();

        int totalAmount = passengerCount * pricePerSeat;

        Payment payment = new Payment();
        payment.setAmount(totalAmount);
        payment.setStatus("SUCCESS");
        payment.setPaymentDate(LocalDate.now().toString());
        payment.setBooking(booking);

        paymentRepository.save(payment);

        booking.setStatus("CONFIRMED");
        booking.setPayment(payment);
        bookingRepository.save(booking);

        TicketResponseDTO ticket = ticketService.generateTicket(booking);

        notificationService.createNotification(
                booking.getUserModel().getId(),
                "Payment successful! Ticket: " + ticket.getTicketNumber()
        );

        emailService.sendEmail(
                booking.getUserModel().getEmail(),
                "Payment Successful",
                "Ticket confirmed. No: " + ticket.getTicketNumber()
        );

        return ticket;
    }
}