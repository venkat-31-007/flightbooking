package com.ey.controller;
 
import com.ey.dto.BookingRequestDTO;
import com.ey.dto.BookingResponseDTO;
import com.ey.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
 
@RestController
@RequestMapping("/api/bookings")
public class BookingController {
 
    private final BookingService bookingService;
 
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
 
    // --- Create a new booking ---
//    @PostMapping
//    public ResponseEntity<BookingResponseDTO> createBooking(
//            @AuthenticationPrincipal UserDetails userDetails,
//            @RequestBody BookingRequestDTO dto) {
//     
//        if (userDetails == null || userDetails.getUsername() == null) {
//            return ResponseEntity.status(401).build(); // or return ResponseEntity.status(401).body(null);
//        }
//     
//        BookingResponseDTO response = bookingService.createBooking(userDetails.getUsername(), dto);
//        return ResponseEntity.status(201).body(response);
//    }
// 
//    // --- Get all bookings for the logged-in user ---
//    @GetMapping("/my")
//    public ResponseEntity<List<BookingResponseDTO>> getBookingsForUser(
//            @AuthenticationPrincipal UserDetails userDetails) {
// 
//        List<BookingResponseDTO> bookings = bookingService.getBookingsByUser(userDetails.getUsername());
//        return ResponseEntity.ok(bookings);
//    }
    @PostMapping
    public ResponseEntity<BookingResponseDTO> createBooking(
            Principal principal,  // use Principal instead of UserDetails
            @RequestBody BookingRequestDTO dto) {
     
        // principal.getName() returns the logged-in user's username/email
        BookingResponseDTO response = bookingService.createBooking(principal.getName(), dto);
        return ResponseEntity.status(201).body(response);
    }
     
    @GetMapping("/my")
    public ResponseEntity<List<BookingResponseDTO>> getBookingsForUser(Principal principal) {
        List<BookingResponseDTO> bookings = bookingService.getBookingsByUser(principal.getName());
        return ResponseEntity.ok(bookings);
    }
 
    // --- Get single booking by ID (must belong to logged-in user) ---
    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingResponseDTO> getBookingById(
            @PathVariable Long bookingId,
            @AuthenticationPrincipal UserDetails userDetails) {
 
        BookingResponseDTO booking = bookingService.getBookingById(bookingId, userDetails.getUsername());
        return ResponseEntity.ok(booking);
    }
 
    // --- Get all bookings (Admin Only) ---
    @GetMapping
    public ResponseEntity<List<BookingResponseDTO>> getAllBookings() {
        List<BookingResponseDTO>all = bookingService.getAllBookings();
        return ResponseEntity.ok(all);
    }
 
    // --- Delete booking (Owner or Admin) ---
    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void> deleteBooking(
    		@PathVariable Long bookingId,
            @AuthenticationPrincipal UserDetails userDetails) {
 
        bookingService.deleteBooking(bookingId, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }
}
 