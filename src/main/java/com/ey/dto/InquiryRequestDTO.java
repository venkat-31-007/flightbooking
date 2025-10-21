package com.ey.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public class InquiryRequestDTO {
	@NotNull(message = "Flight Id is required")
	private Long flightId;
	@NotBlank(message = "Booking Option is required")
	private String bookingOptions;
	@NotNull(message = "Departure date is required")
	@FutureOrPresent(message="Departure date cannot be in past")
	private LocalDate departureDate;
	private LocalDate returnDate;
	@Min(value=1,message="Atleast one passenger is required")
	private int passengerCount;
	@NotBlank(message="Contact number is required")
	private String contactNumber;
	@NotBlank(message="Email is required")
	@Email(message="Invalid Email format")
	private String email;
	private String preferredContactTime;
	private @Valid List<PassengerDTO> passengers;

	public boolean isReturnDateValid() {
		if(bookingOptions==null)
			return true;
		String option=bookingOptions.toUpperCase();
		if((option.equals("ROUND_TRIP")|| option.equals("MULTI_CITY")) && returnDate==null){
			return false;
		}
		return true;
	}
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
