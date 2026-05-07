package project.Flight_Booking_System.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketResponseDTO {

    private String ticketNumber;
    private LocalDate issueDate;
    private Integer bookingId;
}