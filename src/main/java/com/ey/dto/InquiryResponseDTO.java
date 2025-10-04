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

}
