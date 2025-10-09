package com.ey.service;
 
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ey.Repository.BookingRepository;
import com.ey.Repository.FlightRepository;
import com.ey.Repository.PassengerRepository;
import com.ey.Repository.UserRepository;
import com.ey.dto.BookingRequestDTO;
import com.ey.dto.BookingResponseDTO;
import com.ey.dto.PassengerDTO;
import com.ey.entity.Booking;
import com.ey.entity.Flight;
import com.ey.entity.Passenger;
import com.ey.entity.User;
import com.ey.enums.Gender;
import com.ey.exception.ResourceNotFoundException;
 
@Service
@Transactional
public class BookingServiceImpl implements BookingService {
 
    private final BookingRepository bookingRepo;
    private final FlightRepository flightRepo;
    private final UserRepository userRepo;
    private final PassengerRepository passengerRepo;
 
    public BookingServiceImpl(BookingRepository bookingRepo,
                              FlightRepository flightRepo,
                              UserRepository userRepo,
                              PassengerRepository passengerRepo) {
        this.bookingRepo = bookingRepo;
        this.flightRepo = flightRepo;
        this.userRepo = userRepo;
        this.passengerRepo = passengerRepo;
    }
 
    @Override
    public BookingResponseDTO createBooking(String username, BookingRequestDTO dto) {
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
 
        Flight flight = flightRepo.findById(dto.getFlightId())
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found"));
 
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setFlight(flight);
        booking.setBookingDate(dto.getBookingDate());
        booking.setTotalPassengers(dto.getTotalPassengers().size());
        booking.setTotalAmount(flight.getPrice() * dto.getTotalPassengers().size());
 
        // Save booking first to generate ID
        bookingRepo.save(booking);
 
        // Add passengers
        if (dto.getPassengers() != null) {
            List<Passenger> passengers = dto.getPassengers().stream().map(pdto -> {
                Passenger p = new Passenger();
                p.setName(pdto.getName());
                p.setAge(pdto.getAge());
                p.setGender(Gender.valueOf(pdto.getGender().toUpperCase()));
                p.setBooking(booking);
                return p;
            }).collect(Collectors.toList());
 
            passengerRepo.saveAll(passengers);
            booking.setPassengers(passengers);
        }
 
        return mapToDTO(booking);
    }
 
    @Override
    public List<BookingResponseDTO> getBookingsByUser(String username) {
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
 
        return bookingRepo.findByUser(user)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
 
    @Override
    public BookingResponseDTO getBookingById(Long bookingId, String username) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
 
        if (!booking.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Access Denied: You cannot access others' bookings");
        }
 
        return mapToDTO(booking);
    }
 
    @Override
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepo.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
 
    @Override
    public void deleteBooking(Long bookingId, String username) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
 
        if (!booking.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Access Denied: You cannot delete others' bookings");
        }
 
        bookingRepo.delete(booking);
    }
 
    // Helper method to map Entity -> DTO
    private BookingResponseDTO mapToDTO(Booking booking) {
        BookingResponseDTO dto = new BookingResponseDTO();
        dto.setBookingId(booking.getBookingId());
        dto.setUserId(booking.getUser().getUserId());
        dto.setFlightId(booking.getFlight().getFlightId());
        dto.setBookingDate(booking.getBookingDate());
        dto.setTotalPassengers(booking.getTotalPassengers());
        dto.setTotalFare(booking.getTotalAmount());
 
        if (booking.getPassengers() != null) {
            List<PassengerDTO> passengerDTOs = booking.getPassengers().stream().map(p -> {
                PassengerDTO pdto = new PassengerDTO();
                pdto.setName(p.getName());
                pdto.setAge(p.getAge());
                pdto.setGender(p.getGender().name());
                return pdto;
            }).collect(Collectors.toList());
            dto.setPassengers(passengerDTOs);
        }
 
        return dto;
    }
}
 