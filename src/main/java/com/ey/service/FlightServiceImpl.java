package com.ey.service;
 
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.ey.Repository.FlightRepository;
import com.ey.dto.FlightDTO;
import com.ey.entity.Flight;
 
@Service
public class FlightServiceImpl implements FlightService {
 
    @Autowired
    private FlightRepository flightRepo;
 
    @Override
    public void addFlight(FlightDTO flightDTO) {
        validateAndSetDuration(flightDTO);
 
        Flight flight = new Flight();
        flight.setAirline(flightDTO.getAirline());
        flight.setDepartureLocation(flightDTO.getDepartureLocation());
        flight.setArrivalLocation(flightDTO.getArrivalLocation());
        flight.setDepartureTime(flightDTO.getDepartureTime());
        flight.setArrivalTime(flightDTO.getArrivalTime());
        flight.setPrice(flightDTO.getPrice());
        flight.setDuration(flightDTO.getDuration());
        flight.setSeatsAvailable(flightDTO.getSeatsAvailable());
        flight.setRating(flightDTO.getRating());
 
        flightRepo.save(flight);
    }
 
    @Override
    public void deleteFlight(Long flightId) {
        flightRepo.deleteById(flightId);
    }
 
    @Override
    public Flight getFlightById(Long flightId) {
        return flightRepo.findById(flightId).orElse(null);
    }
 
    @Override
    public void updateFlight(Long flightId, FlightDTO flightDTO) {
        Flight flight = flightRepo.findById(flightId).orElse(null);
        if (flight != null) {
            validateAndSetDuration(flightDTO);
 
            flight.setAirline(flightDTO.getAirline());
            flight.setDepartureLocation(flightDTO.getDepartureLocation());
            flight.setArrivalLocation(flightDTO.getArrivalLocation());
            flight.setDepartureTime(flightDTO.getDepartureTime());
            flight.setArrivalTime(flightDTO.getArrivalTime());
            flight.setPrice(flightDTO.getPrice());
            flight.setDuration(flightDTO.getDuration());
            flight.setSeatsAvailable(flightDTO.getSeatsAvailable());
            flight.setRating(flightDTO.getRating());
 
            flightRepo.save(flight);
        }
    }
 
    @Override
    public List<Flight> searchFlight(String from, String to, String date, int passengers) {
        List<Flight> flights = getAllFlights();
 
        if (from != null && !from.isBlank()) {
            String fNorm = from.trim().toLowerCase();
            flights = flights.stream()
                    .filter(fl -> fl.getDepartureLocation() != null &&
                            fl.getDepartureLocation().toLowerCase().contains(fNorm))
                    .collect(Collectors.toList());
        }
 
        if (to != null && !to.isBlank()) {
            String tNorm = to.trim().toLowerCase();
            flights = flights.stream()
                    .filter(fl -> fl.getArrivalLocation() != null &&
                            fl.getArrivalLocation().toLowerCase().contains(tNorm))
                    .collect(Collectors.toList());
        }
 
        if (date != null && !date.isBlank()) {
            flights = flights.stream()
                    .filter(fl -> fl.getDepartureTime() != null &&
                            fl.getDepartureTime().toLocalDate().toString().equals(date))
                    .collect(Collectors.toList());
        }
 
        if (passengers > 0) {
            flights = flights.stream()
                    .filter(fl -> fl.getSeatsAvailable() >= passengers)
                    .collect(Collectors.toList());
        }
 
        // Filter out past flights
        LocalDateTime now = LocalDateTime.now();
        flights = flights.stream()
                .filter(fl -> fl.getDepartureTime() != null && fl.getDepartureTime().isAfter(now))
                .collect(Collectors.toList());
 
        return flights;
    }
 
    @Override
    public List<Flight> getAllFlights() {
        return flightRepo.findAll();
    }
 
    /** ✅ Validate times and auto-calculate duration */
    private void validateAndSetDuration(FlightDTO dto) {
        LocalDateTime dep = dto.getDepartureTime();
        LocalDateTime arr = dto.getArrivalTime();
 
        if (dep == null || arr == null) {
            throw new IllegalArgumentException("Both departure and arrival times are required.");
        }
 
        // Arrival must be after departure
        if (!arr.isAfter(dep)) {
            throw new IllegalArgumentException("Arrival time must be after departure time.");
        }
 
        // Departure must be after current time
        if (dep.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Departure time must be in the future.");
        }
 
        // Calculate duration automatically
        Duration duration = Duration.between(dep, arr);
        dto.setDuration(formatDuration(duration));
    }
 
    /** ✅ Convert Duration to human-readable form (e.g., 2h 45m) */
    private String formatDuration(Duration d) {
        long hours = d.toHours();
        long minutes = d.toMinutesPart();
        return hours + "h " + minutes + "m";
    }
}
 
