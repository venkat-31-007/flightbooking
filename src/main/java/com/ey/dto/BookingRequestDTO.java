package com.ey.dto;

import java.time.LocalDate;
import java.util.List;

import com.ey.entity.Passenger;

public class BookingRequestDTO {
private Long flightId;
private LocalDate bookingDate;
private List<Passenger> totalPassengers;
private List<PassengerDTO> passengers;
public Long getFlightId() {
	return flightId;
}
public void setFlightId(Long flightId) {
	this.flightId = flightId;
}
public LocalDate getBookingDate() {
	return bookingDate;
}
public void setBookingDate(LocalDate bookingDate) {
	this.bookingDate = bookingDate;
}
public List<Passenger> getTotalPassengers() {
	return totalPassengers;
}
public void setTotalPassengers(List<Passenger> totalPassengers) {
	this.totalPassengers = totalPassengers;
}
public List<PassengerDTO> getPassengers() {
	return passengers;
}
public void setPassengers(List<PassengerDTO> passengers) {
	this.passengers = passengers;
}

}
