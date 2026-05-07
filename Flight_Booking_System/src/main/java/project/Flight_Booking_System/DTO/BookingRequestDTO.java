package project.Flight_Booking_System.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingRequestDTO {

    @NotNull(message = "Booking date is required")
    private LocalDate bookingDate;

    @NotNull(message = "Flight id is required")
    @Min(value = 1, message = "Flight id must be valid")
    private Integer flight_id;

    @NotEmpty(message = "Passenger list cannot be empty")
    private List<PassengerRequestDTO> passengerList;
}