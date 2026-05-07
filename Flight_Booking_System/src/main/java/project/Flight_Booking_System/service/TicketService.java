package project.Flight_Booking_System.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import project.Flight_Booking_System.DTO.TicketResponseDTO;
import project.Flight_Booking_System.model.Booking;
import project.Flight_Booking_System.model.Ticket;
import project.Flight_Booking_System.repository.TicketRepository;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    public String generateTicketNumber() {
        return UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 10)
                .toUpperCase();
    }
    public TicketResponseDTO generateTicket(Booking booking) {

        Ticket ticket = new Ticket();
        ticket.setTicketNumber(generateTicketNumber());
        ticket.setIssueDate(LocalDate.now());
        ticket.setBooking(booking);

        Ticket saved = ticketRepository.save(ticket);

        return new TicketResponseDTO(
                saved.getTicketNumber(),
                saved.getIssueDate(),
                booking.getId()
        );
    }
}