package project.Flight_Booking_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.Flight_Booking_System.model.Booking;
import project.Flight_Booking_System.model.Payment;

public interface BookingRepository extends JpaRepository<Booking, Integer> {


}
