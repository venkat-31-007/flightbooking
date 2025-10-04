package com.ey.dto;

import java.time.LocalDate;
import java.util.List;

public class InquiryRequestDTO {
private Long flightId;
private String bookingOptions;
private LocalDate departureDate;
private LocalDate returnDate;
private int passengerCount;
private String contactNumber;
private String email;
private String preferredContactTime;
private List<PassengerDTO> passengers;
public Long getFlightId() {
	return flightId;
}
public void setFlightId(Long flightId) {
	this.flightId = flightId;
}
public String getBookingOptions() {
	return bookingOptions;
}
public void setBookingOptions(String bookingOptions) {
	this.bookingOptions = bookingOptions;
}
public LocalDate getDepartureDate() {
	return departureDate;
}
public void setDepartureDate(LocalDate departureDate) {
	this.departureDate = departureDate;
}
public LocalDate getReturnDate() {
	return returnDate;
}
public void setReturnDate(LocalDate returnDate) {
	this.returnDate = returnDate;
}
public int getPassengerCount() {
	return passengerCount;
}
public void setPassengerCount(int passengerCount) {
	this.passengerCount = passengerCount;
}
public String getContactNumber() {
	return contactNumber;
}
public void setContactNumber(String contactNumber) {
	this.contactNumber = contactNumber;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPreferredContactTime() {
	return preferredContactTime;
}
public void setPreferredContactTime(String preferredContactTime) {
	this.preferredContactTime = preferredContactTime;
}
public List<PassengerDTO> getPassengers() {
	return passengers;
}
public void setPassengers(List<PassengerDTO> passengers) {
	this.passengers = passengers;
}

}
