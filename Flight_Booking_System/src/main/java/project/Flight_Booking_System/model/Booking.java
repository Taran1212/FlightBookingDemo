package project.Flight_Booking_System.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String bookingDate;

    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference("user-booking")
    private UserModel userModel;

    @ManyToOne
    @JoinColumn(name = "flight_id")
    @JsonBackReference("flight-booking")
    private Flight flight;

    @OneToMany(mappedBy = "booking",cascade = CascadeType.ALL)
    @JsonManagedReference("booking-passenger")
    private List<Passenger> passenger = new ArrayList<>();

    @OneToOne(mappedBy = "booking",cascade = CascadeType.ALL)
    @JsonManagedReference("booking-payment")
    private Payment payment;

    @OneToOne(mappedBy = "booking", cascade = CascadeType.ALL)
    @JsonManagedReference("booking-ticket")
    private Ticket ticket;


}
