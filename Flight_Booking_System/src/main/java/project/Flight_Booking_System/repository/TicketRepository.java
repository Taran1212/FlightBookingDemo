package project.Flight_Booking_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.Flight_Booking_System.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket,Integer> {
}
