package com.ey.dto;

import java.time.LocalDate;
import java.util.List;

public class BookingResponseDTO {
	private Long bookingId;
	private Long userId;
	private Long flightId;
	private LocalDate bookingDate;
	private int totalPassengers;
	private double totalPrice;
	private List<PassengerDTO> passengers;
	public Long getBookingId() {
		return bookingId;
	}
	public void setBookingId(Long bookingId) {
		this.bookingId = bookingId;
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
	public LocalDate getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}
	public int getTotalPassengers() {
		return totalPassengers;
	}
	public void setTotalPassengers(int totalPassengers) {
		this.totalPassengers = totalPassengers;
	}
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalFare(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public List<PassengerDTO> getPassengers() {
		return passengers;
	}
	public void setPassengers(List<PassengerDTO> passengers) {
		this.passengers = passengers;
	}
	
}
