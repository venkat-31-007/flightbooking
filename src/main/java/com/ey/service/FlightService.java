package com.ey.service;

import java.util.List;
import java.util.Optional;

import com.ey.dto.FlightDTO;
import com.ey.entity.Flight;

public interface FlightService {
	List<Flight> searchFlight(String from, String to, String date, int passengers);

	void addFlight(FlightDTO flightDto);

	void deleteFlight(Long flightId);

	Flight getFlightById(Long flightId);
	
	void updateFlight(Long flightId,FlightDTO flightDTO);
	List<Flight> getAllFlights();

}
