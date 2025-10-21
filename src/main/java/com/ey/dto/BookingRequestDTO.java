package com.ey.dto;
 
import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotNull;
 
public class BookingRequestDTO {
 
    @NotNull(message = "Flight ID is required")
    private Long flightId;
 
    // ✅ Optional: linked inquiry (to ensure only confirmed inquiries can book)
    private Long inquiryId;
 
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate bookingDate;
 
    private List<PassengerDTO> passengers;
 
    public Long getFlightId() {
        return flightId;
    }
 
    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }
 
    public Long getInquiryId() {
        return inquiryId;
    }
 
    public void setInquiryId(Long inquiryId) {
        this.inquiryId = inquiryId;
    }
 
    public LocalDate getBookingDate() {
        return bookingDate;
    }
 
    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }
 
    public List<PassengerDTO> getPassengers() {
        return passengers;
    }
 
    public void setPassengers(List<PassengerDTO> passengers) {
        this.passengers = passengers;
    }
}
 