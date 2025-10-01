package com.ey.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.Repository.FlightRepository;
import com.ey.dto.FlightDTO;
import com.ey.entity.Flight;


@Service
public class FlightServiceImpl implements FlightService{
@Autowired
private FlightRepository flightRepo;



@Override
public void addFlight(FlightDTO flightDTO) {
	Flight flight=new Flight();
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
	Flight flight=flightRepo.findById(flightId).orElse(null);
	if(flight!=null) {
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
	LocalDateTime localDateTime=LocalDateTime.parse(date,DateTimeFormatter.ISO_LOCAL_DATE_TIME);
	return flightRepo.findByDepartureLocationAndArrivalLocationAndDepartureTimeAndSeatsAvailableGreaterThanEqual(from, to, localDateTime, passengers);
}




}
