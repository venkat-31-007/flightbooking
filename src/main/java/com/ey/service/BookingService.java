package com.ey.service;
 
import java.util.List;
 
import com.ey.dto.BookingRequestDTO;
import com.ey.dto.BookingResponseDTO;
 
public interface BookingService {
 
    BookingResponseDTO createBooking(String username, BookingRequestDTO dto);
 
    List<BookingResponseDTO> getBookingsByUser(String username);
 
    BookingResponseDTO getBookingById(Long bookingId, String username);
 
    List<BookingResponseDTO> getAllBookings(); // Admin only
 
    void deleteBooking(Long bookingId, String username);
}
 