package project.Flight_Booking_System.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import project.Flight_Booking_System.DTO.FlightRequestDTO;
import project.Flight_Booking_System.DTO.FlightResponseDTO;
import project.Flight_Booking_System.service.FlightService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @PostMapping("/addFlight")
    public void addFlight(@Valid @RequestBody FlightRequestDTO flightRequestDTO){
        flightService.addFlight(flightRequestDTO);
    }

    @PutMapping("/updateFlight")
    public FlightResponseDTO updateFlight(@Valid @RequestBody FlightRequestDTO flightRequestDTO){
        return flightService.updateFlight(flightRequestDTO);
    }

    @DeleteMapping("/deleteFlight/{id}")
    public FlightResponseDTO deleteFlight(
            @PathVariable @Min(value = 1, message = "Id must be greater than 0") int id){
        return flightService.deleteFlight(id);
    }

    @GetMapping("/getAllFlights")
    public List<FlightResponseDTO> getAllFlights(){
        return flightService.getAllFlights();
    }

    @GetMapping("/searchFlight")
    public List<FlightResponseDTO> searchFlights(
            @RequestParam @NotBlank(message = "Source cannot be blank") String source,
            @RequestParam @NotBlank(message = "Destination cannot be blank") String destination){

        return flightService.searchFlight(source, destination);
    }
}