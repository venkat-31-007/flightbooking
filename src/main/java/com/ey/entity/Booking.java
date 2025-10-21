package com.ey.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.ey.enums.BookingStatus;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="bookings")
public class Booking {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long bookingId;
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="user_Id",nullable=false)
	private User user;
	@ManyToOne
	@JoinColumn(name="flight_Id",nullable=false)
	private Flight flight;
	
	@OneToMany(mappedBy="booking",cascade=CascadeType.ALL)
	@JsonManagedReference
	private List<Passenger> passengers=new ArrayList<>();
	@Enumerated(EnumType.STRING)
	private BookingStatus status;
	private LocalDate bookingDate=LocalDate.now();
	private double totalAmount;
	private int totalPassengers;
	public Booking() {
		super();
	}

	public Booking(Long bookingId, User user, Flight flight, List<Passenger> passengers, BookingStatus status,
			LocalDate bookingDate, double totalAmount, int totalPassengers) {
		super();
		this.bookingId = bookingId;
		this.user = user;
		this.flight = flight;
		this.passengers = passengers;
		this.status = status;
		this.bookingDate = bookingDate;
		this.totalAmount = totalAmount;
		this.totalPassengers = totalPassengers;
	}

	public Long getBookingId() {
		return bookingId;
	}
	public void setBookingId(Long bookingId) {
		this.bookingId = bookingId;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Flight getFlight() {
		return flight;
	}
	public void setFlight(Flight flight) {
		this.flight = flight;
	}
	public List<Passenger> getPassengers() {
		return passengers;
	}
	public void setPassengers(List<Passenger> passengers) {
		this.passengers = passengers;
	}
	public BookingStatus getStatus() {
		return status;
	}
	public void setStatus(BookingStatus status) {
		this.status = status;
	}
	public LocalDate getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public int getTotalPassengers() {
		return totalPassengers;
	}

	public void setTotalPassengers(int totalPassengers) {
		this.totalPassengers = totalPassengers;
	}

	
	


}
