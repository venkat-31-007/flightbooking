//package com.ey.dto;
//
//import java.time.Instant;
//import java.time.LocalDate;
//import java.util.List;
//
//import com.ey.enums.InquiryStatus;
//
//public class InquiryResponseDTO {
//	private Long inquiryId;
//	private Long userId;
//	private Long flightId;
//	private String bookingOptions;
//	private LocalDate departureDate;
//	private LocalDate returnDate;
//	private int passengerCount;
//	private String contactNumber;
//	private String email;
//	private String preferredContactTime;
//	private InquiryStatus status;
//	private Instant createdAt;
//	private List<PassengerDTO> passengers;
//	
//	public Long getInquiryId() {
//		return inquiryId;
//	}
//	public void setInquiryId(Long inquiryId) {
//		this.inquiryId = inquiryId;
//	}
//	public Long getUserId() {
//		return userId;
//	}
//	public void setUserId(Long userId) {
//		this.userId = userId;
//	}
//	public Long getFlightId() {
//		return flightId;
//	}
//	public void setFlightId(Long flightId) {
//		this.flightId = flightId;
//	}
//	public String getBookingOptions() {
//		return bookingOptions;
//	}
//	public void setBookingOptions(String bookingOptions) {
//		this.bookingOptions = bookingOptions;
//	}
//	public LocalDate getDepartureDate() {
//		return departureDate;
//	}
//	public void setDepartureDate(LocalDate departureDate) {
//		this.departureDate = departureDate;
//	}
//	public LocalDate getReturnDate() {
//		return returnDate;
//	}
//	public void setReturnDate(LocalDate returnDate) {
//		this.returnDate = returnDate;
//	}
//	public int getPassengerCount() {
//		return passengerCount;
//	}
//	public void setPassengerCount(int passengerCount) {
//		this.passengerCount = passengerCount;
//	}
//	public String getContactNumber() {
//		return contactNumber;
//	}
//	public void setContactNumber(String contactNumber) {
//		this.contactNumber = contactNumber;
//	}
//	public String getEmail() {
//		return email;
//	}
//	public void setEmail(String email) {
//		this.email = email;
//	}
//	public String getPreferredContactTime() {
//		return preferredContactTime;
//	}
//	public void setPreferredContactTime(String preferredContactTime) {
//		this.preferredContactTime = preferredContactTime;
//	}
//	public InquiryStatus getStatus() {
//		return status;
//	}
//	public void setStatus(InquiryStatus status) {
//		this.status = status;
//	}
//	public Instant getCreatedAt() {
//		return createdAt;
//	}
//	public void setCreatedAt(Instant createdAt) {
//		this.createdAt = createdAt;
//	}
//	public List<PassengerDTO> getPassengers() {
//		return passengers;
//	}
//	public void setPassengers(List<PassengerDTO> passengers) {
//		this.passengers = passengers;
//	}
//	
//	
//
//}
package com.ey.dto;

import java.time.Instant;

import java.time.LocalDate;

import java.util.List;

import com.ey.enums.InquiryStatus;

public class InquiryResponseDTO {

	private Long inquiryId;

	private Long userId;

	private Long flightId;

	private String bookingOptions;

	private LocalDate departureDate;

	private LocalDate returnDate;

	private int passengerCount;

	private String contactNumber;

	private String email;

	private String preferredContactTime;

	private InquiryStatus status;

	private Instant createdAt;

	private List<PassengerDTO> passengers;

	// ✅ new fields for frontend display

	private String airline;

	private String departureLocation;

	private String arrivalLocation;

	// --- Getters and Setters ---

	public Long getInquiryId() {
		return inquiryId;
	}

	public void setInquiryId(Long inquiryId) {
		this.inquiryId = inquiryId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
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

	public InquiryStatus getStatus() {
		return status;
	}

	public void setStatus(InquiryStatus status) {
		this.status = status;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}

	public List<PassengerDTO> getPassengers() {
		return passengers;
	}

	public void setPassengers(List<PassengerDTO> passengers) {
		this.passengers = passengers;
	}

	// ✅ new getters/setters

	public String getAirline() {
		return airline;
	}

	public void setAirline(String airline) {
		this.airline = airline;
	}

	public String getDepartureLocation() {
		return departureLocation;
	}

	public void setDepartureLocation(String departureLocation) {
		this.departureLocation = departureLocation;
	}

	public String getArrivalLocation() {
		return arrivalLocation;
	}

	public void setArrivalLocation(String arrivalLocation) {
		this.arrivalLocation = arrivalLocation;
	}

}
