package com.ey.entity;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import com.ey.enums.BookingOption;
import com.ey.enums.InquiryStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "inquiries")
public class Inquiry {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long inquiryId;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name = "user_Id", nullable = false)
	private User user;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name = "flight_Id", nullable = false)
	private Flight flight;
	
	@OneToMany(mappedBy="inquiry",cascade=CascadeType.ALL,orphanRemoval=true)
	private List<Passenger> passengers;
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private BookingOption bookingOptions;
	@Column(nullable = false, length = 1000)
	private String passengerDetails;
	@Column(nullable = false)
	private String contactNumber;
	@Column(nullable = false)
	private String email;
	private String preferredContactTime;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private InquiryStatus status;
	@Column(nullable = false)
	private LocalDate departureDate;
	private LocalDate returnDate;
	

	public Inquiry() {
		super();
	}

	

	public Inquiry(Long inquiryId, User user, Flight flight, List<Passenger> passengers, BookingOption bookingOptions,
			String passengerDetails, String contactNumber, String email, String preferredContactTime,
			InquiryStatus status, LocalDate departureDate, LocalDate returnDate) {
		super();
		this.inquiryId = inquiryId;
		this.user = user;
		this.flight = flight;
		this.passengers = passengers;
		this.bookingOptions = bookingOptions;
		this.passengerDetails = passengerDetails;
		this.contactNumber = contactNumber;
		this.email = email;
		this.preferredContactTime = preferredContactTime;
		this.status = status;
		this.departureDate = departureDate;
		this.returnDate = returnDate;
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

	public BookingOption getBookingOptions() {
		return bookingOptions;
	}

	public void setBookingOptions(BookingOption bookingOptions) {
		this.bookingOptions = bookingOptions;
	}

	public String getPassengerDetails() {
		return passengerDetails;
	}

	public void setPassengerDetails(String passengerDetails) {
		this.passengerDetails = passengerDetails;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public List<Passenger> getPassengers() {
		return passengers;
	}

	public void setPassengers(List<Passenger> passengers) {
		this.passengers = passengers;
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

}
