package project.Flight_Booking_System.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String ticketNumber;

    private LocalDate issueDate;

    @OneToOne
    @JoinColumn(name = "booking_id")
    @JsonBackReference("booking-ticket")
    private Booking booking;
}
