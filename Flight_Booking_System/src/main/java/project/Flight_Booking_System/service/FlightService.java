package project.Flight_Booking_System.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import project.Flight_Booking_System.DTO.FlightRequestDTO;
import project.Flight_Booking_System.DTO.FlightResponseDTO;
import project.Flight_Booking_System.Mapper.FlightMapper;
import project.Flight_Booking_System.model.Flight;
import project.Flight_Booking_System.repository.FlightRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private FlightMapper flightMapper;

    public void addFlight(FlightRequestDTO flightRequestDTO){
        Flight flight = flightMapper.mapFlightRequestDTOToFlight(flightRequestDTO);
        flightRepository.save(flight);
    }

    public FlightResponseDTO updateFlight(FlightRequestDTO flightRequestDTO){

        Flight f1 = flightRepository.findByFlightNumber(flightRequestDTO.getFlightNumber());

            if(f1 != null) {
                f1.setFlightNumber(flightRequestDTO.getFlightNumber());
                f1.setSource(flightRequestDTO.getSource());
                f1.setDestination(flightRequestDTO.getDestination());
                f1.setDepartureTime(flightRequestDTO.getDepartureTime());
                f1.setArrivalTime(flightRequestDTO.getArrivalTime());
                f1.setAvailableSeats(flightRequestDTO.getAvailableSeats());
                f1.setTotalSeats(flightRequestDTO.getTotalSeats());

                return flightMapper.mapFlightToFlightResponseDTO(flightRepository.save(f1));
            }

            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"flight not found");

    }

    public FlightResponseDTO deleteFlight(int id){
            Optional<Flight> o1 = flightRepository.findById(id);

            if(o1.isPresent()){
                Flight flight1 = o1.get();

                flightRepository.delete(flight1);

                return flightMapper.mapFlightToFlightResponseDTO(flight1);
            }

            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"flight not found");
    }

    public List<FlightResponseDTO> getAllFlights() {
        List<Flight> flights = flightRepository.findAll();

        return flights.stream().
                map((x)-> flightMapper.mapFlightToFlightResponseDTO(x)).
                collect(Collectors.toList());
    }

    public List<FlightResponseDTO> searchFlight(String source, String destination) {

        List<Flight> flights = flightRepository.findBySourceAndDestination(source,destination);

       return flights.stream()
               .map((x)-> flightMapper.mapFlightToFlightResponseDTO(x)).collect(Collectors.toList());


    }
}
