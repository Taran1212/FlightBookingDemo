package project.Flight_Booking_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.Flight_Booking_System.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Integer> {

    public Payment findByBookingId(Integer bookingId);
}
