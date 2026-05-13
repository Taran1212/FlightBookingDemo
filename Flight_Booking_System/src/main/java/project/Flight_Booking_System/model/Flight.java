package project.Flight_Booking_System.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    private String flightNumber;

    private Integer pricePerSeat;

    private String source;

    private String destination;

    private LocalDateTime departureTime;

    private LocalDateTime arrivalTime;

    private Integer totalSeats;

    private Integer availableSeats;

    @OneToMany(mappedBy = "flight",cascade = CascadeType.ALL)
    @JsonManagedReference("flight-booking")
    private List<Booking> booking = new ArrayList<>();
}
