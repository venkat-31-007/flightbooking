package com.ey.service;
 
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
 
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
 
import com.ey.Repository.BookingRepository;
import com.ey.Repository.FlightRepository;
import com.ey.Repository.InquiryRepository;
import com.ey.Repository.PassengerRepository;
import com.ey.Repository.UserRepository;
import com.ey.dto.BookingRequestDTO;
import com.ey.dto.BookingResponseDTO;
import com.ey.dto.PassengerDTO;
import com.ey.entity.Booking;
import com.ey.entity.Flight;
import com.ey.entity.Inquiry;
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
    private final InquiryRepository inquiryRepo;
 
    public BookingServiceImpl(BookingRepository bookingRepo,
                              FlightRepository flightRepo,
                              UserRepository userRepo,
                              PassengerRepository passengerRepo,
                              InquiryRepository inquiryRepo) {
        this.bookingRepo = bookingRepo;
        this.flightRepo = flightRepo;
        this.userRepo = userRepo;
        this.passengerRepo = passengerRepo;
        this.inquiryRepo = inquiryRepo;
    }
 
    @Override
    public BookingResponseDTO createBooking(String username, BookingRequestDTO dto) {
        // ✅ Use email (username) to find user
        User user = userRepo.findByEmail(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));
 
        Flight flight = flightRepo.findById(dto.getFlightId())
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with id: " + dto.getFlightId()));
 
        // ✅ If linked to an inquiry, ensure it’s confirmed
        if (dto.getInquiryId() != null) {
            Inquiry inquiry = inquiryRepo.findById(dto.getInquiryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Inquiry not found with id: " + dto.getInquiryId()));
            if (!inquiry.getStatus().name().equalsIgnoreCase("CONFIRMED")) {
                throw new IllegalStateException("Cannot book flight unless inquiry is CONFIRMED.");
            }
        }
 
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setFlight(flight);
        booking.setBookingDate(dto.getBookingDate() != null ? dto.getBookingDate() : LocalDate.now());
        int passengerCount = dto.getPassengers() != null ? dto.getPassengers().size() : 0;
        booking.setTotalPassengers(passengerCount);
        booking.setTotalAmount(flight.getPrice() * passengerCount);
 
        bookingRepo.save(booking);
 
        // ✅ Save passengers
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
        User user = userRepo.findByEmail(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + username));
 
        return bookingRepo.findByUser(user)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
 
    @Override
    public BookingResponseDTO getBookingById(Long bookingId, String username) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));
 
        if (!booking.getUser().getEmail().equalsIgnoreCase(username)) {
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
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));
 
        if (!booking.getUser().getEmail().equalsIgnoreCase(username)) {
            throw new RuntimeException("Access Denied: You cannot delete others' bookings");
        }
 
        bookingRepo.delete(booking);
    }
 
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
 