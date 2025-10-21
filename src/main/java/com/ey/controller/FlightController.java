package com.ey.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ey.dto.FlightDTO;
import com.ey.entity.Flight;
import com.ey.service.FlightService;


@RestController
@RequestMapping("/api/flights")
public class FlightController {
	@Autowired
	private FlightService flightService;

	
	@PostMapping("/add")
	public ResponseEntity<?> addFlight(@RequestBody FlightDTO flightDto) {
		flightService.addFlight(flightDto);
		return ResponseEntity.ok("Flight added successfully");
	}


@DeleteMapping("/delete/{flightId}")
public ResponseEntity<?> deleteFlight(@PathVariable Long flightId){
	flightService.deleteFlight(flightId);
	return ResponseEntity.ok("Flight deleted successfully");
	}

//@PreAuthorize("hasAuthority('ADMIN')")
@PutMapping("/update/{flightId}")
public ResponseEntity<String> updateFlight(@PathVariable Long flightId,@RequestBody FlightDTO flightDto) {
	flightService.updateFlight(flightId,flightDto);
	return ResponseEntity.ok("Flight updated successfully");
}

@GetMapping("/search")
public ResponseEntity<List<Flight>> searchFlights(
        @RequestParam(required = false) String from,
        @RequestParam(required = false) String to,
        @RequestParam(required = false) String date,
        @RequestParam(required = false, defaultValue = "1") int passengers,
        @RequestParam(required = false, defaultValue = "false") boolean includePast) {

    List<Flight> result = flightService.searchFlight(from, to, date, passengers);

    if (includePast) {
        return ResponseEntity.ok(result);
    }

    LocalDateTime now = LocalDateTime.now();
    List<Flight> future = result.stream()
            .filter(f -> f.getDepartureTime() != null && f.getDepartureTime().isAfter(now))
            .collect(Collectors.toList());

    return ResponseEntity.ok(future);
}
@GetMapping("/{flightId}")
public ResponseEntity<Flight> getFlightById(@PathVariable Long flightId){
	Flight flight=flightService.getFlightById(flightId);
	if(flight!=null) {
		return ResponseEntity.ok(flight);
	}
	return ResponseEntity.notFound().build();
}


@GetMapping
public ResponseEntity<List<Flight>> getAllFlights(@RequestParam(required = false, defaultValue = "false") boolean includePast) {
    List<Flight> flights = flightService.getAllFlights();
    if (includePast) {
        return ResponseEntity.ok(flights);
    }
    LocalDateTime now = LocalDateTime.now();
    List<Flight> future = flights.stream()
            .filter(f -> f.getDepartureTime() != null && f.getDepartureTime().isAfter(now))
            .collect(Collectors.toList());
    return ResponseEntity.ok(future);
}	
}
