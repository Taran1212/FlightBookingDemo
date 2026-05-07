package project.Flight_Booking_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.Flight_Booking_System.model.Flight;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight,Integer> {

    public List<Flight> findBySourceAndDestination(String source, String destination);

    public Flight findByFlightNumber(String flightNumber);
}
