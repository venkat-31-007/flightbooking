package com.ey.entity;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.ey.enums.BookingOption;
import com.ey.enums.InquiryStatus;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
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
@Table(name = "inquiries")
public class Inquiry {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long inquiryId;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name = "user_Id", nullable = false)
	@JsonIgnore
	private User user;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name = "flight_Id", nullable = false)
	@JsonBackReference(value="flight-inquiry")
	//@JsonIgnore
	private Flight flight;
	
	@OneToMany(mappedBy="inquiry",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.LAZY)
	@JsonManagedReference(value="inquiry-passenger")
	private List<Passenger> passengers=new ArrayList<>();
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private BookingOption bookingOption;
	@Column(nullable = false)
	private String contactNumber;
	@Column(nullable = false)
	private String email;
	private String preferredContactTime;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private InquiryStatus status=InquiryStatus.PENDING;
	@Column(nullable = false)
	private LocalDate departureDate;
	private LocalDate returnDate;
	private int passengerCount;
	private Instant createdAt=Instant.now();
	
	public void addPassenger(Passenger p) {
		passengers.add(p);
		p.setInquiry(this);
	}
	public void removePassenger(Passenger p) {
		passengers.remove(p);
		p.setInquiry(null);
	}

	public Inquiry() {
		super();
	}


	public Inquiry(Long inquiryId, User user, Flight flight, List<Passenger> passengers, BookingOption bookingOption,
			String contactNumber, String email, String preferredContactTime, InquiryStatus status,
			LocalDate departureDate, LocalDate returnDate, int passengerCount, Instant createdAt) {
		super();
		this.inquiryId = inquiryId;
		this.user = user;
		this.flight = flight;
		this.passengers = passengers;
		this.bookingOption = bookingOption;
		this.contactNumber = contactNumber;
		this.email = email;
		this.preferredContactTime = preferredContactTime;
		this.status = status;
		this.departureDate = departureDate;
		this.returnDate = returnDate;
		this.passengerCount = passengerCount;
		this.createdAt = createdAt;
	}
	public Long getInquiryId() {
		return inquiryId;
	}

	public void setInquiryId(Long inquiryId) {
		this.inquiryId = inquiryId;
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
	public BookingOption getBookingOption() {
		return bookingOption;
	}
	public void setBookingType(BookingOption bookingOption) {
		this.bookingOption = bookingOption;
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
	public Instant getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}


}
