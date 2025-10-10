package com.ey.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="flights")
public class Flight {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long flightId;
	@Column(nullable=false)
	private String airline;
	@Column(nullable=false)
	private String departureLocation;
	@Column(nullable=false)
	private String arrivalLocation;
	@Column(nullable=false)
	private LocalDateTime departureTime;
	@Column(nullable=false)
	private LocalDateTime arrivalTime;
	@Column(nullable=false)
	private double price;
	@Column(nullable=false)
	private String duration;
	@Column(nullable=false)
	private int seatsAvailable;
	private double rating;
	@OneToMany(mappedBy="flight",cascade=CascadeType.ALL,fetch=FetchType.LAZY)
	@JsonManagedReference(value="flight-inquiry")
	//@JsonIgnore
	private List<Inquiry> inquiries;
	
	public Flight() {
		super();
	}

	public Flight(Long flightId, String airline, String departureLocation, String arrivalLocation, LocalDateTime departureTime,
			LocalDateTime arrivalTime, double price, String duration, int seatsAvailable, double rating,
			List<Inquiry> inquiries) {
		super();
		this.flightId = flightId;
		this.airline = airline;
		this.departureLocation = departureLocation;
		this.arrivalLocation = arrivalLocation;
		this.departureTime = departureTime;
		this.arrivalTime = arrivalTime;
		this.price = price;
		this.duration = duration;
		this.seatsAvailable = seatsAvailable;
		this.rating = rating;
		this.inquiries = inquiries;
	}

	public Long getFlightId() {
		return flightId;
	}

	public void setFlightId(Long flightId) {
		this.flightId = flightId;
	}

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

	public LocalDateTime getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(LocalDateTime departureTime) {
		this.departureTime = departureTime;
	}

	public LocalDateTime getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(LocalDateTime arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public int getSeatsAvailable() {
		return seatsAvailable;
	}

	public void setSeatsAvailable(int seatsAvailable) {
		this.seatsAvailable = seatsAvailable;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public List<Inquiry> getInquiries() {
		return inquiries;
	}

	public void setInquiries(List<Inquiry> inquiries) {
		this.inquiries = inquiries;
	}
	

}
